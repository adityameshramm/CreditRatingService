package com.comfin.company.dto;

public class AdvSearchCompanySummaryDTO {

	private Integer companyId;
    private String companyName;
    private String industry;

    private BasicInfoDTO basicInfo;
    private FinancialSummaryDTO financialSummary;
    private RatingDTO rating;
    private ComplianceDTO compliance;
    private RiskFlagsDTO riskFlags;
	public Integer getCompanyId() {
		return companyId;
	}
	public void setCompanyId(Integer companyId) {
		this.companyId = companyId;
	}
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
	public BasicInfoDTO getBasicInfo() {
		return basicInfo;
	}
	public void setBasicInfo(BasicInfoDTO basicInfo) {
		this.basicInfo = basicInfo;
	}
	public FinancialSummaryDTO getFinancialSummary() {
		return financialSummary;
	}
	public void setFinancialSummary(FinancialSummaryDTO financialSummary) {
		this.financialSummary = financialSummary;
	}
	public RatingDTO getRating() {
		return rating;
	}
	public void setRating(RatingDTO rating) {
		this.rating = rating;
	}
	public ComplianceDTO getCompliance() {
		return compliance;
	}
	public void setCompliance(ComplianceDTO compliance) {
		this.compliance = compliance;
	}
	public RiskFlagsDTO getRiskFlags() {
		return riskFlags;
	}
	public void setRiskFlags(RiskFlagsDTO riskFlags) {
		this.riskFlags = riskFlags;
	}
}
