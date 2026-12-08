package yetanothercandidate.superpupercrowler.analysisreport;

import com.google.gag.annotation.disclaimer.HandsOff;
import com.google.gag.enumeration.Consequence;

public class Constants {
    public static final String FEIGN_SERVICE = "analysis-report";
    public static final String FEIGN_CLIENT_NAME = "https://" + FEIGN_SERVICE;
    public static final String URL_ROOT = "/api/v1";

    // messaging destinations (the topology is shared between producers and consumers)
    public static final String REPORT_TRIGGER_QUEUE = "reportTriggerQueue";
    public static final String BASIC_ANALYSIS_REPORT_QUEUE = "basicAnalysisReportQueue";
    public static final String LOGIN_FORM_ANALYSIS_REPORT_QUEUE = "loginFormAnalysisReportQueue";

    // shared between different APIs don't change it ever
    @HandsOff(byOrderOf = "interface consistency", onPainOf = Consequence.VOGON_POETRY_RECITAL)
    public static final String REQUEST_ID_HEADER = "X-RID";
}
