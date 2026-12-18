package org.pksf.dss.service;
import org.junit.jupiter.api.*; import org.mockito.*; import org.pksf.dss.entity.*; import org.pksf.dss.repository.*; import org.pksf.dss.dto.ReportDtos.StatusRequest; import org.pksf.dss.exception.ApiException; import java.util.*; import static org.mockito.Mockito.*; import static org.junit.jupiter.api.Assertions.*;
class ReportServiceTest {
 @Mock DisbursementReportRepository reports; @Mock PartnerRepository partners; @InjectMocks ReportService service; DisbursementReport report;
 @BeforeEach void init(){MockitoAnnotations.openMocks(this);report=mock(DisbursementReport.class);when(report.getStatus()).thenReturn(ReportStatus.DRAFT);when(reports.findById(1L)).thenReturn(Optional.of(report));}
 @Test void allowsDraftToSubmitted(){assertDoesNotThrow(()->service.transition(1,new StatusRequest(ReportStatus.SUBMITTED,null)));verify(report).setStatus(ReportStatus.SUBMITTED);}
 @Test void rejectsInvalidTransition(){when(report.getStatus()).thenReturn(ReportStatus.APPROVED);ApiException e=assertThrows(ApiException.class,()->service.transition(1,new StatusRequest(ReportStatus.SUBMITTED,null)));assertEquals(409,e.getStatus().value());}
}
