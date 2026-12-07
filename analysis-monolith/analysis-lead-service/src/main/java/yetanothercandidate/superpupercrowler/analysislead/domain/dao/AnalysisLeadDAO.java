package yetanothercandidate.superpupercrowler.analysislead.domain.dao;

import org.springframework.data.domain.Sort;
import org.springframework.data.repository.PagingAndSortingRepository;
import yetanothercandidate.superpupercrowler.analysislead.domain.model.AnalysisLead;

public interface AnalysisLeadDAO extends PagingAndSortingRepository<AnalysisLead, String> {

    Sort defaultSortOrder = new Sort(new Sort.Order(Sort.Direction.DESC, "createdAt"));
}
