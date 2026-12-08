package yetanothercandidate.superpupercrowler.analysislead.rest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import yetanothercandidate.superpupercrowler.analysislead.Constants;
import yetanothercandidate.superpupercrowler.analysislead.rest.dto.AnalysisLeadCreationRequestDTO;
import yetanothercandidate.superpupercrowler.analysislead.rest.dto.AnalysisLeadCreationResponseDTO;

@Tag(name = "Analysis lead", description = "Analysis lead REST interface")
@FeignClient(Constants.FEIGN_CLIENT_NAME)
@RequestMapping(Constants.URL_ROOT)
public interface AnalysisLeadApi {

    @Operation(summary = "Method creates new analysis lead.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "400", description = "Bad request if: url passed in a wrong format; is not passed at all."),
            @ApiResponse(responseCode = "201", description = "Analysis lead successfully created")
    })
    @RequestMapping(method = RequestMethod.POST, value = "/analysis-lead",
            consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    AnalysisLeadCreationResponseDTO createAnalysisLead(
            @RequestHeader(value=Constants.REQUEST_ID_HEADER, required = false) String requestId,
            @RequestBody AnalysisLeadCreationRequestDTO requestDTO
    );
}
