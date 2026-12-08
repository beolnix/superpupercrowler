package yetanothercandidate.superpupercrowler.analysislead.rest.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Schema(description = "Analysis creation response DTO")
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class AnalysisLeadCreationResponseDTO {
    @Schema(description = "Analysis lead unique id in UUID format.")
    private String uuid;

    @Schema(description = "URL to be analysed.")
    private String url;

    @Schema(description = "Analysis lead creation date time in ISO8601 format with timezone.", example = "2016-02-15T07:42:11.626")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private LocalDateTime createdAt;
}
