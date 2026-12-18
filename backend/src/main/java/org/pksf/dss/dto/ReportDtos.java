package org.pksf.dss.dto;
import jakarta.validation.constraints.*; import java.math.BigDecimal; import java.time.LocalDateTime; import java.util.List; import org.pksf.dss.entity.*;
public class ReportDtos {
 public record CreateReportRequest(@NotNull Long partnerId,@NotBlank @Size(max=15) String fiscalYear,@NotBlank @Size(max=60) String sector,@NotNull @Positive Integer beneficiariesCount,@NotNull @DecimalMin(value="0.01") BigDecimal amountBdt){}
 public record StatusRequest(@NotNull ReportStatus status,String remarks){}
 public record PartnerDto(Long id,String code,String name,String division){public static PartnerDto from(PartnerOrganization p){return new PartnerDto(p.getId(),p.getCode(),p.getName(),p.getDivision());}}
 public record ReportDto(Long id,Long partnerId,String partnerCode,String partnerName,String division,String fiscalYear,String sector,Integer beneficiariesCount,BigDecimal amountBdt,ReportStatus status,String remarks,LocalDateTime createdAt,LocalDateTime updatedAt){public static ReportDto from(DisbursementReport r){var p=r.getPartner();return new ReportDto(r.getId(),p.getId(),p.getCode(),p.getName(),p.getDivision(),r.getFiscalYear(),r.getSector(),r.getBeneficiariesCount(),r.getAmountBdt(),r.getStatus(),r.getRemarks(),r.getCreatedAt(),r.getUpdatedAt());}}
 public record SummaryDto(String division,BigDecimal totalAmountBdt,Long totalBeneficiariesCount){}
 public record ReportPageDto(List<ReportDto> content,int number,int size,long totalElements,int totalPages){}
}
