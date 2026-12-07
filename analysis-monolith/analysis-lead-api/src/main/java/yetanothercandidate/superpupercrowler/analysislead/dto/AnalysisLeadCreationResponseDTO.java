package yetanothercandidate.superpupercrowler.analysislead.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@ApiModel("Analysis creation response DTO")
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class AnalysisLeadCreationResponseDTO {
    @ApiModelProperty("Analysis lead unique id in UUID format.")
    private String uuid;

    @ApiModelProperty("URL to be analysed.")
    private String url;

    @ApiModelProperty(value = "Analysis lead creation date time in ISO8601 format with timezone.", dataType = "LocalDateTime", example = "2016-02-15T07:42:11.626")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private LocalDateTime createdAt;
}
