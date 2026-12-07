package yetanothercandidate.superpupercrowler.analysisreport.service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.stream.binder.test.TestChannelBinderConfiguration;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Import;
import yetanothercandidate.superpupercrowler.analysisworker.messaging.AnalysisWorkerService;

@EnableAutoConfiguration
@SpringBootApplication
@ComponentScan("yetanothercandidate.superpupercrowler")
@Import(TestChannelBinderConfiguration.class)
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
