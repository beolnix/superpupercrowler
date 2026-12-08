package yetanothercandidate.superpupercrowler.analysisreport.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import yetanothercandidate.superpupercrowler.analysisreport.listener.BasicAnalysisReportListener;
import yetanothercandidate.superpupercrowler.analysisreport.listener.LoginFormAnalysisReportListener;
import yetanothercandidate.superpupercrowler.analysisreport.listener.ReportTriggerListener;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.dto.AnalysisReportGenerationTriggerDTO;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.dto.BasicAnalysisReportDTO;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.dto.LoginFormAnalysisReportDTO;

import java.util.function.Consumer;

/**
 * Bean names are the function names referenced by
 * spring.cloud.function.definition and by the "<name>-in-0" bindings, they must differ from the destination names used with StreamBridge.
 * The binder (real broker or in-memory) is chosen by the deployment unit, not by this code.
 */
@Configuration
public class AnalysisReportConsumersConfiguration {

    @Bean
    public Consumer<AnalysisReportGenerationTriggerDTO> reportTriggerConsumer(ReportTriggerListener listener) {
        return listener::handle;
    }

    @Bean
    public Consumer<BasicAnalysisReportDTO> basicAnalysisReportConsumer(BasicAnalysisReportListener listener) {
        return listener::handle;
    }

    @Bean
    public Consumer<LoginFormAnalysisReportDTO> loginFormAnalysisReportConsumer(LoginFormAnalysisReportListener listener) {
        return listener::handle;
    }
}
