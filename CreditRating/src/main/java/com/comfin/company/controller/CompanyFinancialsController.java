package com.comfin.company.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.comfin.company.dto.CompanyFinancialsRequest;
import com.comfin.company.dto.CompanyFinancialsResponse;
import com.comfin.company.service.CompanyFinancialsService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/company")
public class CompanyFinancialsController {
	
	  private static final Logger log =
	            LoggerFactory.getLogger(CompanyFinancialsController.class);

    @Autowired
    private CompanyFinancialsService service;
//
//    @PostMapping("/financials")
//    public CompanyFinancialsResponse getFinancials(
//            @RequestBody CompanyFinancialsRequest request) {
//
//        return service.getConsolidatedReport(request);
//    }
	   @PostMapping("/financials")
	    public ResponseEntity<CompanyFinancialsResponse> getFinancials(
	            @Valid @RequestBody CompanyFinancialsRequest request) {

	        log.info("Financials API called | companyId={} | correlationId={}",
	                request.getCompanyId(), MDC.get("correlationId"));

	        return ResponseEntity.ok(service.getConsolidatedReport(request));
	    }
	}

