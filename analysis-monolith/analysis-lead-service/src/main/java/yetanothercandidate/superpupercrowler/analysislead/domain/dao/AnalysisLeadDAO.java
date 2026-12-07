package yetanothercandidate.superpupercrowler.analysislead.domain.dao;

import org.springframework.data.domain.Sort;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import yetanothercandidate.superpupercrowler.analysislead.domain.model.AnalysisLead;

public interface AnalysisLeadDAO extends CrudRepository<AnalysisLead, String>, PagingAndSortingRepository<AnalysisLead, String> {

    Sort defaultSortOrder = Sort.by(Sort.Direction.DESC, "createdAt");
}
