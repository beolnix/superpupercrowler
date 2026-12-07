package yetanothercandidate.superpupercrowler.analysisworker.messaging;


import org.springframework.messaging.MessageChannel;

public interface AnalysisWorkerService {

    String basicAnalysisQueue = "basicAnalysisQueue";
    String loginFormAnalysisQueue = "loginFormAnalysisQueue";

    MessageChannel basicAnalysisQueue();

    MessageChannel loginFormAnalysisQueue();
}
