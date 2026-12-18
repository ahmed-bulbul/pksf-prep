package org.pksf.dss.service;

import org.pksf.dss.dto.ReportDtos.*;
import org.pksf.dss.entity.*;
import org.pksf.dss.repository.*;
import org.pksf.dss.exception.ApiException;
import org.springframework.http.HttpStatus;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
public class ReportService {
    private final DisbursementReportRepository reports;
    private final PartnerRepository partners;

    public ReportService(DisbursementReportRepository r, PartnerRepository p) {
        reports = r;
        partners = p;
    }

    public List<PartnerDto> partners() {
        return partners.findByActiveTrueOrderByNameAsc().stream().map(PartnerDto::from).toList();
    }

    @Transactional(readOnly = true)
    public ReportPageDto list(int page, int size, String sort, String division, String status, String sector,
                              String fiscalYear, String search) {

        String[] parts = sort == null ? new String[]{"createdAt", "desc"} : sort.split(",");
        String field = Set.of("createdAt", "updatedAt", "amountBdt", "fiscalYear", "status", "sector").contains(parts[0]) ? parts[0] : "createdAt";
        Sort s = Sort.by(parts.length > 1 && parts[1].equalsIgnoreCase("asc") ? Sort.Direction.ASC : Sort.Direction.DESC, field);
        Specification<DisbursementReport> spec = (root, q, cb) -> cb.conjunction();
        if (division != null && !division.isBlank())
            spec = spec.and((r, q, c) -> c.equal(r.join("partner").get("division"), division));
        if (status != null && !status.isBlank()) {
            ReportStatus requestedStatus;
            try {
                requestedStatus = ReportStatus.valueOf(status.trim().toUpperCase(Locale.ROOT));
            } catch (IllegalArgumentException ex) {
                throw new ApiException(HttpStatus.BAD_REQUEST, "Unsupported report status: " + status);
            }
            spec = spec.and((r, q, c) -> c.equal(r.get("status"), requestedStatus));
        }
        if (sector != null && !sector.isBlank()) spec = spec.and((r, q, c) -> c.equal(r.get("sector"), sector));
        if (fiscalYear != null && !fiscalYear.isBlank())
            spec = spec.and((r, q, c) -> c.equal(r.get("fiscalYear"), fiscalYear));
        if (search != null && !search.isBlank()) spec = spec.and((r, q, c) -> {
            var p = r.join("partner");
            String pat = "%" + search.toLowerCase() + "%";
            return c.or(c.like(c.lower(p.get("name")), pat), c.like(c.lower(p.get("code")), pat));
        });
        Page<ReportDto> result = reports.findAll(spec, PageRequest.of(Math.max(0, page), Math.max(1, Math.min(size, 100)), s)).map(ReportDto::from);
        return new ReportPageDto(result.getContent(), result.getNumber(), result.getSize(), result.getTotalElements(), result.getTotalPages());
    }

    public ReportDto create(CreateReportRequest req) {
        PartnerOrganization p = partners.findById(req.partnerId()).filter(PartnerOrganization::isActive).orElseThrow(() -> new ApiException(HttpStatus.BAD_REQUEST, "Partner does not exist or is inactive"));
        return ReportDto.from(reports.save(new DisbursementReport(p, req.fiscalYear(), req.sector(), req.beneficiariesCount(), req.amountBdt())));
    }

    @Transactional
    public ReportDto transition(long id, StatusRequest req) {

        DisbursementReport r = reports.findById(id).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Report not found"));
        ReportStatus to = req.status();
        boolean valid = (r.getStatus() == ReportStatus.DRAFT && to == ReportStatus.SUBMITTED) || (r.getStatus() == ReportStatus.SUBMITTED && (to == ReportStatus.APPROVED || to == ReportStatus.REJECTED));
        if (!valid) throw new ApiException(HttpStatus.CONFLICT, "Invalid report status transition");
        if (to == ReportStatus.REJECTED && (req.remarks() == null || req.remarks().isBlank()))
            throw new ApiException(HttpStatus.BAD_REQUEST, "Remarks are required when rejecting a report");
        r.setStatus(to);
        if (req.remarks() != null) r.setRemarks(req.remarks());
        return ReportDto.from(r);

    }

    public List<SummaryDto> summary() {
        return reports.approvedSummary().stream().map(x -> new SummaryDto(x.getDivision(), x.getTotalAmountBdt(), x.getTotalBeneficiariesCount())).toList();
    }
}
