package yetanothercandidate.superpupercrowler.analysisreport.configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.servers.Server;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springdoc.core.models.GroupedOpenApi;
import yetanothercandidate.superpupercrowler.analysisreport.Constants;

@Slf4j
@Configuration
@ConditionalOnProperty(name = "monolith", matchIfMissing = true, havingValue = "false")
public class AnalysisReportSwaggerConfiguration {

    @Value("${analysis-report-service.hostname:localhost}")
    private String hostname;

    @Value("${server.port:8080}")
    private String port;

    @Bean
    public GroupedOpenApi analysisReportApi() {
        log.info("Instantiating swagger on port: {}", port);
        return GroupedOpenApi.builder()
                .group("analysisReportApi")
                .pathsToMatch(Constants.URL_ROOT + "/**")
                .build();
    }

    @Bean
    public OpenAPI analysisReportApiInfo() {
        return new OpenAPI().addServersItem(new Server().url("http://" + hostname + ":" + port));
    }
}
