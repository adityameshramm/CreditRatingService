package com.comfin.company.dto;

import java.util.List;

import jakarta.validation.constraints.NotNull;

public class CompanyFinancialsRequest {
	 @NotNull(message = "CompanyId is required")
	  private Long companyId;       // Required: The ID of the target company
	 @NotNull(message = "Fiscal Year is required")
	 private Integer fiscalYear;   // Required: The year for which the report is needed
	    
	    List<String> sections;
		public List<String> getSections() {
			return sections;
		}
		public void setSections(List<String> sections) {
			this.sections = sections;
		}
		public Long getCompanyId() {
			return companyId;
		}
		public void setCompanyId(Long companyId) {
			this.companyId = companyId;
		}
		public Integer getFiscalYear() {
			return fiscalYear;
		}
		public void setFiscalYear(Integer fiscalYear) {
			this.fiscalYear = fiscalYear;
		}

}
