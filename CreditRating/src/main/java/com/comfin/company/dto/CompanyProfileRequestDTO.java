package com.comfin.company.dto;

import jakarta.validation.constraints.AssertTrue;

public class CompanyProfileRequestDTO {

	private String companyName;
    private Integer companyId;
    
    @AssertTrue(message = "Either companyName or companyId must be provided")
    public boolean isValidRequest() {
        return (companyName != null && !companyName.isBlank()) || companyId != null;
    }
    
    
    
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public Integer getCompanyId() {
		return companyId;
	}
	public void setCompanyId(Integer companyId) {
		this.companyId = companyId;
	}
}
