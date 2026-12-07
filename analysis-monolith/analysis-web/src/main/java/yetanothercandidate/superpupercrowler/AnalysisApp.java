package yetanothercandidate.superpupercrowler;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@EnableAutoConfiguration
@SpringBootApplication
public class AnalysisApp {

    public static void main(String[] args) throws Exception {
        SpringApplication.run(AnalysisApp.class, args);
    }

}
