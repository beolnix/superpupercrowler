package yetanothercandidate.superpupercrowler.analysislead.service;

import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.mockito.stubbing.Answer;
import org.springframework.cloud.stream.function.StreamBridge;
import yetanothercandidate.superpupercrowler.analysislead.domain.dao.AnalysisLeadDAO;
import yetanothercandidate.superpupercrowler.analysislead.domain.model.AnalysisLead;
import yetanothercandidate.superpupercrowler.analysislead.rest.dto.AnalysisLeadCreationResponseDTO;
import yetanothercandidate.superpupercrowler.analysislead.errors.Critical;
import yetanothercandidate.superpupercrowler.analysisreport.Constants;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.dto.AnalysisReportGenerationTriggerDTO;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;

// write mockito unit test without google in a bus achievement unlocked
@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
public class AnalysisLeadServiceTestCase {

    @Mock
    private AnalysisLeadDAO analysisLeadDAO;

    @Mock
    private StreamBridge streamBridge;

    @Captor
    private ArgumentCaptor<AnalysisLead> analysisLeadCaptor = ArgumentCaptor.forClass(AnalysisLead.class);

    @Captor
    private ArgumentCaptor<Object> analysisReportTriggerCaptor = ArgumentCaptor.forClass(Object.class);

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
        Mockito.when(streamBridge.send(any(String.class), any())).thenReturn(true);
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
        Mockito.verify(streamBridge, Mockito.only()).send(Mockito.eq(Constants.REPORT_TRIGGER_QUEUE), analysisReportTriggerCaptor.capture());
        assertNotNull(analysisReportTriggerCaptor.getValue());

        AnalysisReportGenerationTriggerDTO reportDTO = (AnalysisReportGenerationTriggerDTO) analysisReportTriggerCaptor.getValue();
        assertEquals(validUrl, reportDTO.getUrl());
        assertEquals(validUuid, reportDTO.getAnalysisLeadUUID());
    }

    @Test
    public void somethingWentWrongWithDatabase() {
        // given
        Mockito.when(analysisLeadDAO.save(any(AnalysisLead.class))).thenThrow(new RuntimeException());
        final String validUrl = "http://google.com";
        final String validUuid = "154194fb-12b5-4351-8553-81bdf6232704";

        // when / then
        // exception Critical.class must be thrown
        assertThrows(Critical.class, () -> service.processAnalysisLeadCreationRequest("123", validUrl, validUuid));
    }
}
