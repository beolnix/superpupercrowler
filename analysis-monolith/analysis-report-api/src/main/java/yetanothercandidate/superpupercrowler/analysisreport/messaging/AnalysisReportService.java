package yetanothercandidate.superpupercrowler.analysisreport.messaging;


import org.springframework.messaging.MessageChannel;

public interface AnalysisReportService {

    String reportTriggerQueue = "reportTriggerQueue";
    String basicAnalysisReportQueue = "basicAnalysisReportQueue";
    String loginFormAnalysisReportQueue = "loginFormAnalysisReportQueue";

    MessageChannel reportTriggerQueue();

    MessageChannel basicAnalysisReportQueue();

    MessageChannel loginFormAnalysisReportQueue();
}
