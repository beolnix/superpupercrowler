package yetanothercandidate.superpupercrowler.analysislead.domain.model;

import lombok.Builder;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document
@Data
@Builder
public class AnalysisLead {

    @Id
    private String id;

    @Indexed
    private String url;

    private LocalDateTime createdAt;
}
