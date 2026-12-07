package yetanothercandidate.superpupercrowler.analysisreport.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document
public class LinksAnalysisReport {
    @Id
    private String analysisLeadUUID;

    private List<Link> links;
}
