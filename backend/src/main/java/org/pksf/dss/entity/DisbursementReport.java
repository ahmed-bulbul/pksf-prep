package org.pksf.dss.entity;
import jakarta.persistence.*; import java.math.BigDecimal; import java.time.LocalDateTime;

@Entity
@Table(name = "disbursement_reports")
public class DisbursementReport {
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;

 @ManyToOne(fetch = FetchType.LAZY, optional = false)
 @JoinColumn(name = "partner_id", nullable = false)
 private PartnerOrganization partner;

 @Column(name = "fiscal_year", nullable = false, length = 15)
 private String fiscalYear;

 @Column(nullable = false, length = 60)
 private String sector;

 @Column(name = "beneficiaries_count", nullable = false)
 private Integer beneficiariesCount;

 @Column(name = "amount_bdt", nullable = false, precision = 15, scale = 2)
 private BigDecimal amountBdt;

 @Enumerated(EnumType.STRING)
 @Column(nullable = false, length = 20)
 private ReportStatus status = ReportStatus.DRAFT;

 @Column(columnDefinition = "text")
 private String remarks;

 @Column(name = "created_at", nullable = false)
 private LocalDateTime createdAt;

 @Column(name = "updated_at", nullable = false)
 private LocalDateTime updatedAt;

 protected DisbursementReport() {
 }

 public DisbursementReport(PartnerOrganization p, String fy, String sector, Integer count, BigDecimal amount) {
  this.partner = p;
  this.fiscalYear = fy;
  this.sector = sector;
  this.beneficiariesCount = count;
  this.amountBdt = amount;
 }

 @PrePersist
 void create() {
  createdAt = updatedAt = LocalDateTime.now();
 }

 @PreUpdate
 void update() {
  updatedAt = LocalDateTime.now();
 }

 public Long getId() {
  return id;
 }

 public PartnerOrganization getPartner() {
  return partner;
 }

 public String getFiscalYear() {
  return fiscalYear;
 }

 public String getSector() {
  return sector;
 }

 public Integer getBeneficiariesCount() {
  return beneficiariesCount;
 }

 public BigDecimal getAmountBdt() {
  return amountBdt;
 }

 public ReportStatus getStatus() {
  return status;
 }

 public String getRemarks() {
  return remarks;
 }

 public LocalDateTime getCreatedAt() {
  return createdAt;
 }

 public LocalDateTime getUpdatedAt() {
  return updatedAt;
 }

 public void setStatus(ReportStatus s) {
  status = s;
 }

 public void setRemarks(String r) {
  remarks = r;
 }
}
