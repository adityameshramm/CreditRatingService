package com.comfin.company.service;

import java.util.List;
import java.util.Map;

import com.comfin.company.dto.CompanyProfileRequestDTO;
import com.comfin.company.dto.CompanyProfileResponseDTO;

public interface CompanyService {

	 List<CompanyProfileResponseDTO>  getCompanySearch(CompanyProfileRequestDTO request);
	 Map<String, Object> getCompanyProfile(CompanyProfileRequestDTO request);
}
