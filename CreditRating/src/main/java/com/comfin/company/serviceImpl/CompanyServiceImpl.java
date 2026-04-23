package com.comfin.company.serviceImpl;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.comfin.company.converter.CompanyConverter;
import com.comfin.company.dto.CompanyProfileRequestDTO;
import com.comfin.company.dto.CompanyProfileResponseDTO;
import com.comfin.company.exception.BadRequestException;
import com.comfin.company.exception.CompanyNotFoundException;
import com.comfin.company.jdbcrepository.CompanyRepository;
import com.comfin.company.service.CompanyService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.dao.EmptyResultDataAccessException;

@Service
public class CompanyServiceImpl implements CompanyService {

    @Autowired
    private CompanyRepository repository;

    @Autowired
    private CompanyConverter converter;
   
    
    private ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public  List<CompanyProfileResponseDTO>  getCompanySearch(CompanyProfileRequestDTO request) {

    	  if (request == null || request.getCompanyName() == null) {
    	        throw new BadRequestException("Name is required");
    	    }

    	    List<Map<String, Object>> dbData = repository.getCompanyProfile(request);

    	    if (dbData == null || dbData.isEmpty()) {
    	        throw new CompanyNotFoundException("Company not found for given keyword");
    	    }

    	    return converter.convertToResponseList(dbData);
    }
    
    @Override
    public Map<String, Object> getCompanyProfile(CompanyProfileRequestDTO request) {
    	
    	  if (request == null || request.getCompanyId() == null) {
    	        throw new BadRequestException("CompanyId is required");
    	    }

      	Integer companyId = request.getCompanyId();
      	
        Map<String, Object> response = new HashMap<>();       

//        // SIMPLE
//        response.put("basicInfo", repository.getBasicInfo(companyId));
//        response.put("summary", repository.getSummary(companyId));
        // EmptyResultDataAccessException:
        try {
            response.put("basicInfo", repository.getBasicInfo(companyId));
            response.put("summary", repository.getSummary(companyId));
        } catch (EmptyResultDataAccessException ex) {
            throw new CompanyNotFoundException("Company not found with id=" + companyId);
        }

        // LIST
        response.put("management", repository.getManagement(companyId));
        response.put("shareholding", repository.getShareholding(companyId));
        response.put("disclosures", repository.getDisclosures(companyId));
        response.put("activities", repository.getActivities(companyId));
        response.put("news", repository.getNews(companyId));

//        // JSON
//        String financialJson = repository.getFinancialsJson(companyId);
//        //response.put("financials", repository.getFinancialsJson(companyId));
//        response.put("financials", objectMapper.readValue(financialJson, List.class));
//        response.put("borrowings", repository.getBorrowingsJson(companyId));
//        response.put("litigations", repository.getLitigationsJson(companyId));
//        response.put("compliance", repository.getComplianceJson(companyId));
//        response.put("capitalMarket", repository.getCapitalMarketJson(companyId));
//        response.put("Profile", repository.getBusinessProfileJson(companyId));
        
        
        String financialJson = repository.getFinancialsJson(companyId);
        try {
            // This line "unboxes" the JSON string into a Java List
            response.put("financials", objectMapper.readValue(financialJson, List.class));
        } catch (Exception e) {
            // If the DB returns NULL or "[]", we catch the error and put a safe empty list
            response.put("financials", Collections.emptyList());
        }
        String getBorrowingJson = repository.getBorrowingsJson(companyId);
        try {
            response.put("borrowings", objectMapper.readValue(getBorrowingJson, List.class));
        } catch (Exception e) {
            response.put("borrowings", Collections.emptyList());
        }
        String getLitigationJson = repository.getLitigationsJson(companyId);
        try {
            response.put("litigations", objectMapper.readValue(getLitigationJson, List.class));
        } catch (Exception e) {
            response.put("litigations", Collections.emptyList());
        }
        String getComplianceJson = repository.getComplianceJson(companyId);
        try {
            response.put("compliance", objectMapper.readValue(getComplianceJson, List.class));
        } catch (Exception e) {
            response.put("compliance", Collections.emptyList());
        }
        String getCapitalMarketJson = repository.getCapitalMarketJson(companyId);
        try {
            response.put("capitalMarket", objectMapper.readValue(getCapitalMarketJson, Map.class));
        } catch (Exception e) {
            response.put("capitalMarket", Collections.emptyList());
        }
        String getBusinessProfileJson = repository.getBusinessProfileJson(companyId);
        try {
            response.put("Profile", objectMapper.readValue(getBusinessProfileJson, Map.class));
        } catch (Exception e) {
            response.put("Profile", Collections.emptyList());
        }
//        // STORED PROCEDURES
//        response.put("financialSummarySP", repository.getFinancialSummarySP(companyId));
//        response.put("borrowingsSummarySP", repository.getBorrowingsSummarySP(companyId));
//        response.put("litigationSummarySP", repository.getLitigationSummarySP(companyId));

        return response;
    }
}