package yetanothercandidate.superpupercrowler.analysisreport.domain.dao;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import yetanothercandidate.superpupercrowler.analysisreport.domain.model.LinksAnalysisReport;

public interface LinksAnalysisReportDAO extends CrudRepository<LinksAnalysisReport, String>, PagingAndSortingRepository<LinksAnalysisReport, String> {
}
