package yetanothercandidate.superpupercrowler.analysisreport.domain.dao;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import yetanothercandidate.superpupercrowler.analysisreport.domain.model.BasicAnalysisReport;
import yetanothercandidate.superpupercrowler.analysisreport.domain.model.LoginFormAnalysisReport;

import java.util.Optional;

public interface LoginFormAnalysisReportDAO extends CrudRepository<LoginFormAnalysisReport, String>, PagingAndSortingRepository<LoginFormAnalysisReport, String> {
    Optional<LoginFormAnalysisReport> findByAnalysisLeadUUID(String analysisLeadUUID);
}
