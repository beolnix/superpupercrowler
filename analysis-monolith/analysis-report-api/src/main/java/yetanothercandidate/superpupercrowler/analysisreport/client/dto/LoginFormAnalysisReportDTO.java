package yetanothercandidate.superpupercrowler.analysisreport.client.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LoginFormAnalysisReportDTO {
    private String analysisLeadUUID;

    private Boolean isSuccessful;

    private String errorMessage;

    private Boolean hasLoginForm;

    private String url;
}
