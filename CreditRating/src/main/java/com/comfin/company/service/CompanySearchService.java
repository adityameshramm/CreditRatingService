package com.comfin.company.service;

import com.comfin.company.dto.AdvanceSearchResponseDto;
import com.comfin.company.dto.AdvancedSearchRequest;

public interface CompanySearchService {
	
	AdvanceSearchResponseDto advancedSearch(AdvancedSearchRequest request);

}
