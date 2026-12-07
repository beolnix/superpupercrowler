package yetanothercandidate.superpupercrowler.analysisreport.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document
public class BasicAnalysisReport {

    @Id
    private String id;

    @Indexed
    private String analysisLeadUUID;

    private String htmlDocumentVersion;

    private String title;

    private List<Heading> headingsInfo;

    private Long amountOfInternalLinks;

    private Long amountOfExternalLinks;

    private Boolean isSuccessful;

    private String errorMessage;

    private String url;

}
