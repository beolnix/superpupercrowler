package yetanothercandidate.superpupercrowler.analysisworker.messaging.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class BasicAnalysisRequestDTO {

    private String analysisLeadUUID;

    private String requestId;

    private String url;
}
