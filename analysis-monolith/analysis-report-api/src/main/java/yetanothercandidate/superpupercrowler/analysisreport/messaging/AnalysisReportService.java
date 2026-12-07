package yetanothercandidate.superpupercrowler.analysisreport.messaging;


import org.springframework.cloud.stream.annotation.Output;
import org.springframework.messaging.MessageChannel;

public interface AnalysisReportService {

    String reportTriggerQueue = "reportTriggerQueue";
    String basicAnalysisReportQueue = "basicAnalysisReportQueue";
    String loginFormAnalysisReportQueue = "loginFormAnalysisReportQueue";

    @Output(reportTriggerQueue)
    MessageChannel reportTriggerQueue();

    @Output(basicAnalysisReportQueue)
    MessageChannel basicAnalysisReportQueue();

    @Output(loginFormAnalysisReportQueue)
    MessageChannel loginFormAnalysisReportQueue();
}
