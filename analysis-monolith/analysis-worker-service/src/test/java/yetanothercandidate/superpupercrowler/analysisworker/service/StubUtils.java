package yetanothercandidate.superpupercrowler.analysisworker.service;

import org.apache.commons.io.IOUtils;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

public class StubUtils {

    public static Document getValidHtml4Document() {
        return getContentOfFile("/testdata/validhtmlpage4.html");
    }

    public static Document getValidHtml5Document() {
        return getContentOfFile("/testdata/validhtmlpage5.html");
    }

    public static Document getGithubLoginFormPageDocument() {
        return getContentOfFile("/testdata/githubloginpage.html");
    }

    public static Document getSpiegelLoginFormPageDocument() {
        return getContentOfFile("/testdata/spiegelloginpage.html");
    }

    private static Document getContentOfFile(String filepath) {
        try {
            String htmlStr = IOUtils.toString(StubUtils.class.getResourceAsStream(filepath));
            return Jsoup.parse(htmlStr);
        } catch (Exception e) {
            throw new RuntimeException("loooser, haha!");
        }
    }
}
