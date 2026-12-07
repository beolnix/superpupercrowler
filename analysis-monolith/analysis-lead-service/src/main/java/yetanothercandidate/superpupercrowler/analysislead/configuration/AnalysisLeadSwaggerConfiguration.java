package yetanothercandidate.superpupercrowler.analysislead.configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.servers.Server;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springdoc.core.models.GroupedOpenApi;
import yetanothercandidate.superpupercrowler.analysislead.Constants;

@Slf4j
@Configuration
@ConditionalOnProperty(name = "monolith", matchIfMissing = true, havingValue = "false")
public class AnalysisLeadSwaggerConfiguration {

    @Value("${analysis-lead-service.hostname:localhost}")
    private String hostname;

    @Value("${server.port:8080}")
    private String port;

    @Bean
    public GroupedOpenApi analysisLeadApi() {
        log.info("Instantiating swagger on port: {}", port);
        return GroupedOpenApi.builder()
                .group("analysisLeadApi")
                .pathsToMatch(Constants.URL_ROOT + "/**")
                .build();
    }

    @Bean
    public OpenAPI analysisLeadApiInfo() {
        return new OpenAPI().addServersItem(new Server().url("http://" + hostname + ":" + port));
    }
}
