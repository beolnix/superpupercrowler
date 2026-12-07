package yetanothercandidate.superpupercrowler.analysisreport.client.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class BasicAnalysisReportDTO {
    private String analysisLeadUUID;

    private String htmlDocumentVersion;

    private String title;

    private List<HeadingDTO> headingsInfo;

    private Long amountOfInternalLinks;

    private Long amountOfExternalLinks;

    private Boolean isSuccessful;

    private String errorMessage;

    private String url;
}
