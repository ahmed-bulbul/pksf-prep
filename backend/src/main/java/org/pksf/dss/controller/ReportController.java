package org.pksf.dss.controller;

import org.pksf.dss.dto.ReportDtos.*;
import org.pksf.dss.service.ReportService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200")
public class ReportController {
    private final ReportService service;

    public ReportController(ReportService s) {
        service = s;
    }

    @GetMapping("/partners")
    public List<PartnerDto> partners() {
        return service.partners();
    }

    @GetMapping("/reports")
    public ReportPageDto list(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size,
                              @RequestParam(defaultValue = "createdAt,desc") String sort,
                              @RequestParam(required = false) String division,
                              @RequestParam(required = false) String status,
                              @RequestParam(required = false) String sector,
                              @RequestParam(required = false) String fiscalYear,
                              @RequestParam(required = false) String search) {
        return service.list(page, size, sort, division, status, sector, fiscalYear, search);
    }

    @PostMapping("/reports")
    public ResponseEntity<ReportDto> create(@Valid @RequestBody CreateReportRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(req));
    }

    @PatchMapping("/reports/{id}/status")
    public ReportDto transition(@PathVariable long id, @Valid @RequestBody StatusRequest req) {
        return service.transition(id, req);
    }

    @GetMapping("/reports/summary")
    public List<SummaryDto> summary() {
        return service.summary();
    }
}
