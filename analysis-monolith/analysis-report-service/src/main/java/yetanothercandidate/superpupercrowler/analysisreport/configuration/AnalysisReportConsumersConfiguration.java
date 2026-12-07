package yetanothercandidate.superpupercrowler.analysisreport.configuration;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import yetanothercandidate.superpupercrowler.analysisreport.listener.BasicAnalysisReportListener;
import yetanothercandidate.superpupercrowler.analysisreport.listener.LoginFormAnalysisReportListener;
import yetanothercandidate.superpupercrowler.analysisreport.listener.ReportTriggerListener;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.AnalysisReportService;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.dto.AnalysisReportGenerationTriggerDTO;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.dto.BasicAnalysisReportDTO;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.dto.LoginFormAnalysisReportDTO;

import java.util.function.Consumer;

/**
 * Bean names are the function names referenced by
 * spring.cloud.function.definition and by the "&lt;name&gt;-in-0" bindings.
 * In the monolith the messages are delivered in-process, so nothing is bound to a broker.
 */
@Configuration
@ConditionalOnProperty(name = "monolith", matchIfMissing = true, havingValue = "false")
public class AnalysisReportConsumersConfiguration {

    @Bean(AnalysisReportService.reportTriggerQueue)
    public Consumer<AnalysisReportGenerationTriggerDTO> reportTriggerConsumer(ReportTriggerListener listener) {
        return listener::handle;
    }

    @Bean(AnalysisReportService.basicAnalysisReportQueue)
    public Consumer<BasicAnalysisReportDTO> basicAnalysisReportConsumer(BasicAnalysisReportListener listener) {
        return listener::handle;
    }

    @Bean(AnalysisReportService.loginFormAnalysisReportQueue)
    public Consumer<LoginFormAnalysisReportDTO> loginFormAnalysisReportConsumer(LoginFormAnalysisReportListener listener) {
        return listener::handle;
    }
}
