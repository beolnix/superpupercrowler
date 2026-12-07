package yetanothercandidate.superpupercrowler.analysisreport.service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.stream.annotation.EnableBinding;
import org.springframework.context.annotation.ComponentScan;
import springfox.documentation.swagger2.annotations.EnableSwagger2;
import yetanothercandidate.superpupercrowler.analysisreport.listener.AnalysisReportLocal;
import yetanothercandidate.superpupercrowler.analysisworker.messaging.AnalysisWorkerService;

@EnableAutoConfiguration
@SpringBootApplication
@ComponentScan("yetanothercandidate.superpupercrowler")
@EnableSwagger2
@EnableBinding({AnalysisReportLocal.class, AnalysisWorkerService.class})
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
