package com.comfin.company.converter;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;

import com.comfin.company.dto.CompanyProfileResponseDTO;

@Component
public class CompanyConverter {

//    public CompanyProfileResponseDTO convertToResponse(List<Map<String, Object>> dbData) {
//
//        CompanyProfileResponseDTO response = new CompanyProfileResponseDTO();
//
//        response.setCompanyName((String) dbData.get("company_name"));
//        response.setIndustry((String) dbData.get("industry"));
//        response.setCeo((String) dbData.get("ceo"));
//        response.setEmployees((Integer) dbData.get("employees"));
//
//        return response;
//    }
	public List<CompanyProfileResponseDTO> convertToResponseList(List<Map<String, Object>> dbList) {

	    List<CompanyProfileResponseDTO> responseList = new ArrayList<>();

	    for (Map<String, Object> dbData : dbList) {

	        CompanyProfileResponseDTO response = new CompanyProfileResponseDTO();

	        response.setCompanyName((String) dbData.get("company_name"));
	        response.setIndustry((String) dbData.get("industry"));
	        response.setCeo((String) dbData.get("ceo"));
	        response.setEmployees((Integer) dbData.get("employees"));

	        responseList.add(response);
	    }

	    return responseList;
	}
}
