package org.pksf.dss.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.pksf.dss.entity.*;

import java.util.*;

public interface DisbursementReportRepository extends JpaRepository<DisbursementReport, Long>, JpaSpecificationExecutor<DisbursementReport> {
    interface SummaryRow {
        String getDivision();

        java.math.BigDecimal getTotalAmountBdt();

        Long getTotalBeneficiariesCount();
    }

    @Query("select p.division as division, sum(r.amountBdt) as totalAmountBdt, sum(r.beneficiariesCount) as totalBeneficiariesCount from DisbursementReport r join r.partner p where r.status=org.pksf.dss.entity.ReportStatus.APPROVED group by p.division order by p.division")
    List<SummaryRow> approvedSummary();
}
