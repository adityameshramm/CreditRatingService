package com.comfin.company.dto;

import jakarta.validation.constraints.Min;

public class AdvancedSearchRequest {
	private String industry;
	private String registrationOffice;

	private Double minOperatingIncome;
	private Double maxOperatingIncome;

	private Integer financialYear;

	private String ratingType;
	private String listingDetails;

	private String directorName;
	private String productName;

	private String chargeHolderName;
	private Double minChargeAmount;
	
	@Min(0)
	private Integer page = 0;

	@Min(1)
	private Integer pageSize = 10;
	
	 public Integer getPage() {
			return page;
		}
		public void setPage(Integer page) {
			this.page = page;
		}
		public Integer getPageSize() {
			return pageSize;
		}
		public void setPageSize(Integer pageSize) {
			this.pageSize = pageSize;
		}
		public String getSortBy() {
			return sortBy;
		}
		public void setSortBy(String sortBy) {
			this.sortBy = sortBy;
		}
		public String getSortDirection() {
			return sortDirection;
		}
		public void setSortDirection(String sortDirection) {
			this.sortDirection = sortDirection;
		}
	 private String sortBy = "company_id";
	    private String sortDirection = "asc";
	
	
	public String getIndustry() {
		return industry;
	}
	public void setIndustry(String industry) {
		this.industry = industry;
	}
	public String getRegistrationOffice() {
		return registrationOffice;
	}
	public void setRegistrationOffice(String registrationOffice) {
		this.registrationOffice = registrationOffice;
	}
	public Double getMinOperatingIncome() {
		return minOperatingIncome;
	}
	public void setMinOperatingIncome(Double minOperatingIncome) {
		this.minOperatingIncome = minOperatingIncome;
	}
	public Double getMaxOperatingIncome() {
		return maxOperatingIncome;
	}
	public void setMaxOperatingIncome(Double maxOperatingIncome) {
		this.maxOperatingIncome = maxOperatingIncome;
	}
	public Integer getFinancialYear() {
		return financialYear;
	}
	public void setFinancialYear(Integer financialYear) {
		this.financialYear = financialYear;
	}
	public String getRatingType() {
		return ratingType;
	}
	public void setRatingType(String ratingType) {
		this.ratingType = ratingType;
	}
	public String getListingDetails() {
		return listingDetails;
	}
	public void setListingDetails(String listingDetails) {
		this.listingDetails = listingDetails;
	}
	public String getDirectorName() {
		return directorName;
	}
	public void setDirectorName(String directorName) {
		this.directorName = directorName;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public String getChargeHolderName() {
		return chargeHolderName;
	}
	public void setChargeHolderName(String chargeHolderName) {
		this.chargeHolderName = chargeHolderName;
	}
	public Double getMinChargeAmount() {
		return minChargeAmount;
	}
	public void setMinChargeAmount(Double minChargeAmount) {
		this.minChargeAmount = minChargeAmount;
	}


}
