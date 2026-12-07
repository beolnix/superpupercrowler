package yetanothercandidate.superpupercrowler.analysisworker.service;

import lombok.extern.slf4j.Slf4j;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Slf4j
@Service
public class HtmlReaderService {

    // because static methods sucks from mocking perspective
    public Document readDocument(String url) throws IOException {
        return Jsoup.connect(url).get();
    }
}
