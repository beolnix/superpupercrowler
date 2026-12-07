package yetanothercandidate.superpupercrowler.analysisworker.service;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.*;
import org.mockito.runners.MockitoJUnitRunner;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.dto.BasicAnalysisReportDTO;
import yetanothercandidate.superpupercrowler.analysisworker.service.utils.AnalysisWorkerUtils;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.mockito.Matchers.any;

@RunWith(MockitoJUnitRunner.class)
public class BasicAnalysisServiceTestCase {

    @Mock
    private AnalysisWorkerUtils utils;

    @InjectMocks
    private BasicAnalysisService service;

    @Captor
    ArgumentCaptor<BasicAnalysisReportDTO> captor = ArgumentCaptor.forClass(BasicAnalysisReportDTO.class);

    @Test
    public void smokeTestHtml4() throws Exception {
        // given
        Mockito.when(utils.retriveContent(any())).thenReturn(StubUtils.getValidHtml4Document());

        // when
        service.processBasicAnalysis("http://internal.com", "123", "123");

        // then
        Mockito.verify(utils, Mockito.atLeastOnce()).sendBasicAnalysisReport(captor.capture());
        BasicAnalysisReportDTO result = captor.getValue();
        assertNotNull(result);
        assertTrue(result.getIsSuccessful());
        assertEquals("Swagger UI", result.getTitle());
        assertEquals("-//W3C//DTD HTML 4.01//EN", result.getHtmlDocumentVersion());
    }

    @Test
    public void smokeTestHtml5() throws Exception {
        // given
        Mockito.when(utils.retriveContent(any())).thenReturn(StubUtils.getValidHtml5Document());

        // when
        service.processBasicAnalysis("http://internal.com", "123", "123");

        // then
        Mockito.verify(utils, Mockito.atLeastOnce()).sendBasicAnalysisReport(captor.capture());
        BasicAnalysisReportDTO result = captor.getValue();
        assertNotNull(result);
        assertEquals("HTML 5", result.getHtmlDocumentVersion());
    }


}
