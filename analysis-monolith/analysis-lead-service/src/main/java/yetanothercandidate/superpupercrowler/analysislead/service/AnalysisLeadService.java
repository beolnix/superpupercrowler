package yetanothercandidate.superpupercrowler.analysislead.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;
import yetanothercandidate.superpupercrowler.analysislead.domain.dao.AnalysisLeadDAO;
import yetanothercandidate.superpupercrowler.analysislead.domain.model.AnalysisLead;
import yetanothercandidate.superpupercrowler.analysislead.dto.AnalysisLeadCreationResponseDTO;
import yetanothercandidate.superpupercrowler.analysislead.errors.Critical;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.AnalysisReportService;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.dto.AnalysisReportGenerationTriggerDTO;

import java.time.LocalDateTime;

@Slf4j
@Service
public class AnalysisLeadService {

    // dependencies
    private final AnalysisLeadDAO analysisLeadDAO;
    private final AnalysisReportService analysisReportService;

    @Autowired
    public AnalysisLeadService(AnalysisLeadDAO analysisLeadDAO, AnalysisReportService analysisReportService) {
        this.analysisLeadDAO = analysisLeadDAO;
        this.analysisReportService = analysisReportService;
    }

    public AnalysisLeadCreationResponseDTO processAnalysisLeadCreationRequest(String requestId, String url, String uuid) {
        AnalysisLead analysisLead = AnalysisLead.builder()
                .createdAt(LocalDateTime.now())
                .id(uuid)
                .url(url)
                .build();

        AnalysisLead persistedAnalysisLead = save(analysisLead);
        triggerAnalysisReportGeneration(analysisLead, requestId);
        return toAnalysisLeadResponseDTO(persistedAnalysisLead);
    }

    private AnalysisLead save(AnalysisLead analysisLead) {
        try {
            return analysisLeadDAO.save(analysisLead);
        } catch (Exception e) {
            log.error("Critical error in communication with database {}", e.getMessage(), e);
            throw new Critical(e);
        }
    }

    private void triggerAnalysisReportGeneration(AnalysisLead analysisLead, String requestId) {
        analysisReportService.reportTriggerQueue().send(
                MessageBuilder.withPayload(
                        AnalysisReportGenerationTriggerDTO.builder()
                                .analysisLeadUUID(analysisLead.getId())
                                .url(analysisLead.getUrl())
                                .requestId(requestId)
                                .build()
                ).build()

        );
    }

    private AnalysisLeadCreationResponseDTO toAnalysisLeadResponseDTO(AnalysisLead analysisLead) {
        return AnalysisLeadCreationResponseDTO.builder()
                .uuid(analysisLead.getId())
                .createdAt(analysisLead.getCreatedAt())
                .url(analysisLead.getUrl())
                .build();
    }
}
