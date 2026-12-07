package yetanothercandidate.superpupercrowler.analysisworker.service;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.DocumentType;
import org.jsoup.nodes.Node;
import org.jsoup.select.Elements;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.dto.BasicAnalysisReportDTO;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.dto.HeadingDTO;
import yetanothercandidate.superpupercrowler.analysisworker.error.ProcessingAborted;
import yetanothercandidate.superpupercrowler.analysisworker.service.utils.AnalysisWorkerUtils;

import java.net.URI;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static yetanothercandidate.superpupercrowler.analysisworker.service.utils.ErrorHandlingUtils.logAndReThrow;

@Slf4j
@Service
public class BasicAnalysisService {

    private static final String HTML_VERSION_UNKNOWN = "HTML VERSION UNKNOWN";
    private static final String HTML_5_VERSION = "HTML 5";
    private static final String HTML_5_DOCTYPE = "<!DOCTYPE HTML>";
    private final AnalysisWorkerUtils utils;

    @Autowired
    public BasicAnalysisService(AnalysisWorkerUtils utils) {
        this.utils = utils;
    }

    public void processBasicAnalysis(String url, String requestId, String analysisLeadUUID) throws ProcessingAborted {
        Document doc = utils.retriveContent(url);
        log.info("request:{}; report:{}; the content of the page received: {} symbols",
                requestId, analysisLeadUUID, doc.body().toString().length());

        String title = logAndReThrow(doc::title, url);
        log.info("request:{}; report:{}; the title of the page received: {}",
                requestId, analysisLeadUUID, title);

        String htmlVersion = detectHtmlVersion(doc);
        log.info("request:{}; report:{}; the html version of the document detected as {}",
                requestId, analysisLeadUUID, htmlVersion);

        List<HeadingDTO> headings = aggregateHeadings(doc);
        log.info("request:{}; report:{}; aggregated {} headings",
                requestId, analysisLeadUUID, headings.size());

        Long amountOfInternalLinks = logAndReThrow(() -> calculateInternalLinks(doc, url), url);
        log.info("request:{}; report:{}; internal links detected: {}",
                requestId, analysisLeadUUID, amountOfInternalLinks);

        Long amountOfExternalLinks = logAndReThrow(() -> calculateExternalLinks(doc, url), url);
        log.info("request:{}; report:{}; external links detected: {}",
                requestId, analysisLeadUUID, amountOfExternalLinks);

        BasicAnalysisReportDTO reportDTO = BasicAnalysisReportDTO.builder()
                .analysisLeadUUID(analysisLeadUUID)
                .isSuccessful(true)
                .requestId(requestId)
                .title(title)
                .url(url)
                .htmlDocumentVersion(htmlVersion)
                .headings(headings)
                .amountOfInternalLinks(amountOfInternalLinks)
                .amountOfExternalLinks(amountOfExternalLinks)
                .build();
        log.info("request:{}; report:{}; Processing completed successfully, sending out basic report DTO: {}",
                requestId, analysisLeadUUID, reportDTO);
        utils.sendBasicAnalysisReport(reportDTO);
    }

    private List<HeadingDTO> aggregateHeadings(Document doc) {
        return IntStream.range(1, 100)
                .mapToObj((level) -> {
                    Elements elements = doc.select("h" + level);
                    int amount = elements.size();
                    return new HeadingDTO(level, (long) amount);
                })
                .filter(headingDTO -> headingDTO.getAmount() > 0)
                .collect(Collectors.toList());
    }

    private Long calculateInternalLinks(Document doc, String url) {
        Elements links = doc.select("a");
        return links.stream().filter((elem) -> {
            String urlToCheck = elem.attr("href");
            return ifDomainMatches(url, urlToCheck);
        }).count();
    }

    private Long calculateExternalLinks(Document doc, String url) {
        Elements links = doc.select("a");
        long internalLingsAmount = links.stream().filter((elem) -> {
            String urlToCheck = elem.attr("href");
            return ifDomainMatches(url, urlToCheck);
        }).count();

        // lets assume everything which is error or external is external
        return links.size() - internalLingsAmount;
    }

    private boolean ifDomainMatches(String url1, String url2) {
        try {
            URI uri1 = new URI(url1);
            String host1 = uri1.getHost();

            URI uri2 = new URI(url2);
            String host2 = uri2.getHost();

            return Objects.equals(host1, host2);
        } catch (Exception e) {
            log.trace("can't detect if domain is the same: {}", e.getMessage(), e);
            return false;
        }
    }

    private String detectHtmlVersion(Document doc) {
        List<Node> nods = doc.childNodes();
        for (Node node : nods) {
            if (node instanceof DocumentType) {
                DocumentType documentType = (DocumentType) node;
                return extractExactVertion(documentType.toString(), documentType.attr("publicid"));
            }
        }
        return HTML_VERSION_UNKNOWN;
    }

    private String extractExactVertion(String documentType, String publicId) {
        if (HTML_5_DOCTYPE.equals(documentType.toUpperCase())) {
            return HTML_5_VERSION;
        } else if (StringUtils.isNotBlank(publicId)) {
            return publicId;
        }

        return HTML_VERSION_UNKNOWN;
    }
}
