package yetanothercandidate.superpupercrowler.analysislead;

import com.google.gag.annotation.disclaimer.HandsOff;
import com.google.gag.enumeration.Consequence;

public class Constants {
    public static final String FEIGN_SERVICE = "analysis-creation";
    public static final String FEIGN_CLIENT_NAME = "https://" + FEIGN_SERVICE;
    public static final String URL_ROOT = "/api/v1";

    // shared between different APIs don't change it ever
    @HandsOff(byOrderOf = "interface consistency", onPainOf = Consequence.VOGON_POETRY_RECITAL)
    public static final String REQUEST_ID_HEADER = "X-RID";
}
