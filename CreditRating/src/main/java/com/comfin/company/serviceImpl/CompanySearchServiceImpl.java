package com.comfin.company.serviceImpl;

import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.comfin.company.converter.AdvanceSearchMapper;
import com.comfin.company.dto.AdvSearchCompanySummaryDTO;
import com.comfin.company.dto.AdvanceSearchResponseDto;
import com.comfin.company.dto.AdvancedSearchRequest;
import com.comfin.company.exception.CompanyNotFoundException;
import com.comfin.company.jdbcrepository.AdvanceSearchRepository;
import com.comfin.company.service.CompanySearchService;

@Service
public class CompanySearchServiceImpl implements CompanySearchService {
	
	private static final Logger log = LoggerFactory.getLogger(CompanySearchServiceImpl.class);

	
	@Autowired
	private AdvanceSearchRepository repository;
	
	

//	@Override
//	public AdvanceSearchResponseDto advancedSearch(AdvancedSearchRequest request) {
//
//		List<AdvSearchCompanySummaryDTO> companies = repository.advancedsearch(request);
//
//		//List<AdvSearchCompanySummaryDTO> companies = rows.stream().map(AdvanceSearchMapper::map).toList();
//
//		AdvanceSearchResponseDto response = new AdvanceSearchResponseDto();
//		response.setCompanies(companies);
//		response.setTotalRecords(companies.size());
//		response.setPage(1);
//		response.setPageSize(companies.size());
//		
//		
//
//		return response;
//	}
	
	//enhanced api
	
	@Override
	public AdvanceSearchResponseDto advancedSearch(AdvancedSearchRequest request) {

	    long start = System.currentTimeMillis();

	    try {
	        log.info("Executing advanced search | correlationId={}", MDC.get("correlationId"));

	        // ✅ Get response from repository
	        AdvanceSearchResponseDto response = repository.advancedsearch(request);

	        // ✅ Null-safe check
	        if (response.getCompanies() == null || response.getCompanies().isEmpty()) {
	            throw new CompanyNotFoundException("No companies found for given criteria");
	        }

	        long time = System.currentTimeMillis() - start;

	        log.info("Advanced search completed | totalRecords={} | time={} ms | correlationId={}",
	                response.getTotalRecords(),
	                time,
	                MDC.get("correlationId"));

	        return response;

	    } catch (CompanyNotFoundException ex) {
	        log.warn("No companies found | correlationId={} | message={}",
	                MDC.get("correlationId"), ex.getMessage());
	        throw ex;

	    } catch (Exception ex) {
	        log.error("Error in advanced search | correlationId={}",
	                MDC.get("correlationId"), ex);
	        throw ex;
	    }
	}
}