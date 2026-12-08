package yetanothercandidate.superpupercrowler.analysisapp.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.servers.Server;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springdoc.core.models.GroupedOpenApi;
import yetanothercandidate.superpupercrowler.analysislead.Constants;

@Slf4j
@Configuration
public class MonolithAppSwaggerConfiguration {

    @Value("${analysis-app.hostname:localhost}")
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
    public GroupedOpenApi analysisReportApi() {
        return GroupedOpenApi.builder()
                .group("analysisReportApi")
                .pathsToMatch(Constants.URL_ROOT + "/**")
                .build();
    }

    @Bean
    public OpenAPI analysisLeadApiInfo() {
        return new OpenAPI().addServersItem(new Server().url("http://" + hostname + ":" + port));
    }
}
