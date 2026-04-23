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

import com.comfin.company.dto.AdvanceSearchResponseDto;
import com.comfin.company.dto.AdvancedSearchRequest;
import com.comfin.company.service.CompanySearchService;

import jakarta.validation.Valid;

//@RestController
//@RequestMapping("/company")
//public class AdvanceSearchController {
//	
//	@Autowired
//	private CompanySearchService service;
	
//	@PostMapping("/advancedsearch")
//	public ResponseEntity<AdvanceSearchResponseDto> search(
//	        @RequestBody AdvancedSearchRequest request) {
//
//	    return ResponseEntity.ok(service.advancedSearch(request));
//	}
	//enhanced api
	
	@RestController
	@RequestMapping("/company")
	public class AdvanceSearchController {

	    private static final Logger log = LoggerFactory.getLogger(AdvanceSearchController.class);

	    @Autowired
	    private CompanySearchService service;

	    @PostMapping("/advancedsearch")
	    public ResponseEntity<AdvanceSearchResponseDto> search(
	            @Valid @RequestBody AdvancedSearchRequest request) {

	        log.info("Advanced search API called | correlationId={}", MDC.get("correlationId"));

	        return ResponseEntity.ok(service.advancedSearch(request));
	    }
	}


