package yetanothercandidate.superpupercrowler.analysisreport.messaging.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AnalysisReportGenerationTriggerDTO {

    private String analysisLeadUUID;

    private String requestId;

    private String url;
}
