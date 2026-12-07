package yetanothercandidate.superpupercrowler.analysisreport.domain.dao;

import org.springframework.data.repository.PagingAndSortingRepository;
import yetanothercandidate.superpupercrowler.analysisreport.domain.model.LinksAnalysisReport;

public interface LinksAnalysisReportDAO extends PagingAndSortingRepository<LinksAnalysisReport, String> {
}
