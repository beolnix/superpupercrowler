package yetanothercandidate.superpupercrowler.analysisworker.configuration;

import com.fasterxml.classmate.TypeResolver;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.context.request.async.DeferredResult;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.builders.ResponseMessageBuilder;
import springfox.documentation.schema.ModelRef;
import springfox.documentation.schema.WildcardType;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger.web.UiConfiguration;
import yetanothercandidate.superpupercrowler.analysisworker.Constants;

import java.time.LocalDate;

import static com.google.common.collect.Lists.newArrayList;
import static springfox.documentation.schema.AlternateTypeRules.newRule;

@Slf4j
@Configuration
@ConditionalOnProperty(name = "monolith", matchIfMissing = true, havingValue = "false")
public class AnalysisWorkerSwaggerConfiguration {

    @Autowired
    private TypeResolver typeResolver;

    @Value("${analysis-worker-service.hostname:localhost}")
    private String hostname;

    @Value("${server.port:8080}")
    private String port;

    @Bean
    public Docket analysisReportApi() {
        log.info("Instantiating swagger on port: {}", port);
        return new Docket(DocumentationType.SWAGGER_2)
                .host(hostname + ":" + port)
                .select()
                .apis(RequestHandlerSelectors.any())
                .paths((path) -> path.startsWith(Constants.URL_ROOT))
                .build()
                .pathMapping("/")
                .directModelSubstitute(LocalDate.class, String.class)
                .genericModelSubstitutes(ResponseEntity.class)
                .alternateTypeRules(newRule(typeResolver.resolve(DeferredResult.class, typeResolver.resolve(ResponseEntity.class, WildcardType.class)), typeResolver.resolve(WildcardType.class)))
                .useDefaultResponseMessages(false)
                .globalResponseMessage(RequestMethod.GET, newArrayList(new ResponseMessageBuilder().code(500).message("500 message").responseModel(new ModelRef("Error")).build()));
    }

    @Bean
    UiConfiguration uiConfig() {
        return new UiConfiguration("validatorUrl");
    }
}
