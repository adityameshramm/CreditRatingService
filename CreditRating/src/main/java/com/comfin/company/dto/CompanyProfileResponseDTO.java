package com.comfin.company.dto;

public class CompanyProfileResponseDTO {

	    private String companyName;
	    private String industry;
	    private String ceo;
	    private Integer employees;
		public String getCompanyName() {
			return companyName;
		}
		public void setCompanyName(String companyName) {
			this.companyName = companyName;
		}
		public String getIndustry() {
			return industry;
		}
		public void setIndustry(String industry) {
			this.industry = industry;
		}
		public String getCeo() {
			return ceo;
		}
		public void setCeo(String ceo) {
			this.ceo = ceo;
		}
		public Integer getEmployees() {
			return employees;
		}
		public void setEmployees(Integer employees) {
			this.employees = employees;
		}
}
