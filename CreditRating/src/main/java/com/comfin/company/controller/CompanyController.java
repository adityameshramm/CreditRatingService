package com.comfin.company.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.comfin.company.dto.CompanyProfileRequestDTO;
import com.comfin.company.service.CompanyService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/company")
public class CompanyController {
	
	@Autowired
    private CompanyService companyService;
	
	 @PostMapping("/search")
	    public ResponseEntity<?> getCompanySearch(
	    		 @Valid @RequestBody CompanyProfileRequestDTO request) {

	        return ResponseEntity.ok(
	                companyService.getCompanySearch(request)
	        );
	    }
	 @PostMapping("/profile")
	    public ResponseEntity<Map<String, Object>> getCompanyProfile(
	    		@Valid @RequestBody CompanyProfileRequestDTO request) {

	        Map<String, Object> response = companyService.getCompanyProfile(request);
	        return ResponseEntity.ok(response);
	    }
	}


