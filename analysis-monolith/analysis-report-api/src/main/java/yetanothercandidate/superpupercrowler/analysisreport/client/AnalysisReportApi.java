package yetanothercandidate.superpupercrowler.analysisreport.client;

import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseStatus;
import yetanothercandidate.superpupercrowler.analysisreport.Constants;
import yetanothercandidate.superpupercrowler.analysisreport.client.dto.BasicAnalysisReportDTO;
import yetanothercandidate.superpupercrowler.analysisreport.client.dto.LoginFormAnalysisReportDTO;

@Tag(name = "Analysis report", description = "Analysis report REST interface")
@FeignClient(Constants.FEIGN_CLIENT_NAME)
@RequestMapping(Constants.URL_ROOT)
public interface AnalysisReportApi {

    @Operation(summary = "Method returns basic analysis report if it has been received for provided analysis lead UUID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "404", description = "Basic Analysis report has not yet been received for provided analysis lead UUID"),
            @ApiResponse(responseCode = "200", description = "Basic analysis report has been found")
    })
    @RequestMapping(method = RequestMethod.GET, value = "/basic-analysis-report/{analysisLeadUUID}",
            produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.OK)
    public BasicAnalysisReportDTO getBasicAnalysisReport(@PathVariable("analysisLeadUUID") String analysisLeadUUID);

    @Operation(summary = "Method returns login form analysis report if it has been received for provided analysis lead UUID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "404", description = "Login form Analysis report has not yet been received for provided analysis lead UUID"),
            @ApiResponse(responseCode = "200", description = "Login form analysis report has been found")
    })
    @RequestMapping(method = RequestMethod.GET, value = "/login-form-analysis-report/{analysisLeadUUID}",
            produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.OK)
    public LoginFormAnalysisReportDTO getLoginFormAnalysisReport(@PathVariable("analysisLeadUUID") String analysisLeadUUID);
}
