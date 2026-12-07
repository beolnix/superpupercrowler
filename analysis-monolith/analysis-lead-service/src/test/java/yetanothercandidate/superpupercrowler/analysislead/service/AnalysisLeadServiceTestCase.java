package yetanothercandidate.superpupercrowler.analysislead.service;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.*;
import org.mockito.runners.MockitoJUnitRunner;
import org.mockito.stubbing.Answer;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import yetanothercandidate.superpupercrowler.analysislead.domain.dao.AnalysisLeadDAO;
import yetanothercandidate.superpupercrowler.analysislead.domain.model.AnalysisLead;
import yetanothercandidate.superpupercrowler.analysislead.dto.AnalysisLeadCreationResponseDTO;
import yetanothercandidate.superpupercrowler.analysislead.errors.Critical;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.AnalysisReportService;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.dto.AnalysisReportGenerationTriggerDTO;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.mockito.Matchers.any;

// write mockito unit test without google in a bus achievement unlocked
@RunWith(MockitoJUnitRunner.class)
public class AnalysisLeadServiceTestCase {

    @Mock
    private AnalysisLeadDAO analysisLeadDAO;

    @Mock
    private AnalysisReportService analysisReportService;

    @Mock
    private MessageChannel messageChannel;

    @Captor
    private ArgumentCaptor<AnalysisLead> analysisLeadCaptor = ArgumentCaptor.forClass(AnalysisLead.class);

    @Captor
    private ArgumentCaptor<Message> analysisReportTriggerCaptor = ArgumentCaptor.forClass(Message.class);

    @InjectMocks
    private AnalysisLeadService service;

    private Answer<AnalysisLead> answerToReturnArgument = invocation -> {
        Object[] args = invocation.getArguments();
        return (AnalysisLead) args[0];
    };

    @Test
    public void smokeTest() {
        // given
        Mockito.when(analysisLeadDAO.save(any(AnalysisLead.class))).thenAnswer(answerToReturnArgument);
        Mockito.when(analysisReportService.reportTriggerQueue()).thenReturn(messageChannel);
        final String validUrl = "http://google.com";
        final String validUuid = "154194fb-12b5-4351-8553-81bdf6232704";

        // when
        AnalysisLeadCreationResponseDTO response = service.processAnalysisLeadCreationRequest("123", validUrl, validUuid);

        // then
        // result verification
        assertNotNull(response);
        assertNotNull(response.getCreatedAt());
        assertEquals(validUrl, response.getUrl());
        assertEquals(validUuid, response.getUuid());

        // interaction with DAO verification
        Mockito.verify(analysisLeadDAO, Mockito.only()).save(analysisLeadCaptor.capture());
        assertNotNull(analysisLeadCaptor.getValue());
        assertEquals(validUrl, analysisLeadCaptor.getValue().getUrl());
        assertEquals(validUuid, analysisLeadCaptor.getValue().getId());

        // interaction with queue verification
        Mockito.verify(messageChannel, Mockito.only()).send(analysisReportTriggerCaptor.capture());
        assertNotNull(analysisReportTriggerCaptor.getValue());
        assertNotNull(analysisReportTriggerCaptor.getValue().getPayload());

        AnalysisReportGenerationTriggerDTO reportDTO = (AnalysisReportGenerationTriggerDTO) analysisReportTriggerCaptor.getValue().getPayload();
        assertEquals(validUrl, reportDTO.getUrl());
        assertEquals(validUuid, reportDTO.getAnalysisLeadUUID());
    }

    @Test(expected = Critical.class)
    public void somethingWentWrongWithDatabase() {
        // given
        Mockito.when(analysisLeadDAO.save(any(AnalysisLead.class))).thenThrow(new RuntimeException());
        final String validUrl = "http://google.com";
        final String validUuid = "154194fb-12b5-4351-8553-81bdf6232704";

        // when
        AnalysisLeadCreationResponseDTO response = service.processAnalysisLeadCreationRequest("123", validUrl, validUuid);

        // then
        // nothing happens, exception Critical.class must be thrown
    }
}
