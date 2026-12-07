package yetanothercandidate.superpupercrowler.analysisreport.listener;


import org.springframework.cloud.stream.annotation.Input;
import org.springframework.messaging.SubscribableChannel;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.AnalysisReportService;

public interface AnalysisReportLocal {

    @Input(AnalysisReportService.reportTriggerQueue)
    SubscribableChannel reportTriggerQueue();

    @Input(AnalysisReportService.basicAnalysisReportQueue)
    SubscribableChannel basicAnalysisReportQueue();

    @Input(AnalysisReportService.loginFormAnalysisReportQueue)
    SubscribableChannel loginFormAnalysisReportQueue();
}
