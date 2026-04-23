package com.comfin.company.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class CompanyFinancialsResponse {
//    // Core Data (From Query 1)
//    private String companyName;
//    private String cin;
//    private Integer fiscalYear;
//    private IncomeStatementDTO incomeStatement;
//    private BalanceSheetDTO balanceSheet;
//    private AdjustedFinancialsDTO adjustedData;
//    
//    // Collection Data (From Query 2 & 3)
//    private List<StatutoryDueDTO> statutoryDues;
//    private List<SalesBreakupDTO> salesBreakup;
//    private List<RelatedPartyTransactionDTO> transactions;
//	public String getCompanyName() {
//		return companyName;
//	}
//	public void setCompanyName(String companyName) {
//		this.companyName = companyName;
//	}
//	public String getCin() {
//		return cin;
//	}
//	public void setCin(String cin) {
//		this.cin = cin;
//	}
//	public Integer getFiscalYear() {
//		return fiscalYear;
//	}
//	public void setFiscalYear(Integer fiscalYear) {
//		this.fiscalYear = fiscalYear;
//	}
//	public IncomeStatementDTO getIncomeStatement() {
//		return incomeStatement;
//	}
//	public void setIncomeStatement(IncomeStatementDTO incomeStatement) {
//		this.incomeStatement = incomeStatement;
//	}
//	public BalanceSheetDTO getBalanceSheet() {
//		return balanceSheet;
//	}
//	public void setBalanceSheet(BalanceSheetDTO balanceSheet) {
//		this.balanceSheet = balanceSheet;
//	}
//	public AdjustedFinancialsDTO getAdjustedData() {
//		return adjustedData;
//	}
//	public void setAdjustedData(AdjustedFinancialsDTO adjustedData) {
//		this.adjustedData = adjustedData;
//	}
//	public List<StatutoryDueDTO> getStatutoryDues() {
//		return statutoryDues;
//	}
//	public void setStatutoryDues(List<StatutoryDueDTO> statutoryDues) {
//		this.statutoryDues = statutoryDues;
//	}
//	public List<SalesBreakupDTO> getSalesBreakup() {
//		return salesBreakup;
//	}
//	public void setSalesBreakup(List<SalesBreakupDTO> salesBreakup) {
//		this.salesBreakup = salesBreakup;
//	}
//	public List<RelatedPartyTransactionDTO> getTransactions() {
//		return transactions;
//	}
//	public void setTransactions(List<RelatedPartyTransactionDTO> transactions) {
//		this.transactions = transactions;
//	}
	// --- 1. Master Identification ---
    private Long companyId;
    private String companyName;
    private String cin;
    private Integer fiscalYear;
    private Long periodId; // Essential for mapping collection queries

    // --- 2. Financial Statements (1-to-1) ---
    private IncomeStatementDTO incomeStatement;
    private BalanceSheetDTO balanceSheet;
    private AdjustedFinancialsDTO adjustedData;
    
    
 // Columns from Interim_Ratios & Auditor_Details (Direct Mapping)
    private BigDecimal operatingMarginPct;
    private BigDecimal debtEquityRatio;
    private BigDecimal currentRatio;
    private String auditorName;
    private String auditOpinion;

    // Columns from CMA & Indebtedness
    private BigDecimal netSalesTurnover;
    private BigDecimal salesVariancePercentage;
    private BigDecimal totalIndebtedness;
    private BigDecimal interestDueUnpaid;

    // --- 3. Granular Collections (1-to-Many) ---
    // These align with your specific table columns (undisputed_amount, domestic_manufactured, etc.)
    private List<StatutoryDueDTO> statutoryDues;
    private List<SalesBreakupDTO> salesBreakup;
    private List<RelatedPartyTransactionDTO> transactions;
    
    
    //// --- Risk and Analytical Fields ---
    private String riskStatus;  // e.g., "STABLE", "CRITICAL_RED_FLAG", "WATCHLIST"
    private String ratingNote;  // e.g., "Immediate Attention: Unpaid Interest detected."
    
	public Long getCompanyId() {
		return companyId;
	}
	public void setCompanyId(Long companyId) {
		this.companyId = companyId;
	}
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public String getCin() {
		return cin;
	}
	public void setCin(String cin) {
		this.cin = cin;
	}
	public Integer getFiscalYear() {
		return fiscalYear;
	}
	public void setFiscalYear(Integer fiscalYear) {
		this.fiscalYear = fiscalYear;
	}
	public Long getPeriodId() {
		return periodId;
	}
	public void setPeriodId(Long periodId) {
		this.periodId = periodId;
	}
	public IncomeStatementDTO getIncomeStatement() {
		return incomeStatement;
	}
	public void setIncomeStatement(IncomeStatementDTO incomeStatement) {
		this.incomeStatement = incomeStatement;
	}
	public BalanceSheetDTO getBalanceSheet() {
		return balanceSheet;
	}
	public void setBalanceSheet(BalanceSheetDTO balanceSheet) {
		this.balanceSheet = balanceSheet;
	}
	public AdjustedFinancialsDTO getAdjustedData() {
		return adjustedData;
	}
	public void setAdjustedData(AdjustedFinancialsDTO adjustedData) {
		this.adjustedData = adjustedData;
	}
	public BigDecimal getOperatingMarginPct() {
		return operatingMarginPct;
	}
	public void setOperatingMarginPct(BigDecimal operatingMarginPct) {
		this.operatingMarginPct = operatingMarginPct;
	}
	public BigDecimal getDebtEquityRatio() {
		return debtEquityRatio;
	}
	public void setDebtEquityRatio(BigDecimal debtEquityRatio) {
		this.debtEquityRatio = debtEquityRatio;
	}
	public BigDecimal getCurrentRatio() {
		return currentRatio;
	}
	public void setCurrentRatio(BigDecimal currentRatio) {
		this.currentRatio = currentRatio;
	}
	public String getAuditorName() {
		return auditorName;
	}
	public void setAuditorName(String auditorName) {
		this.auditorName = auditorName;
	}
	public String getAuditOpinion() {
		return auditOpinion;
	}
	public void setAuditOpinion(String auditOpinion) {
		this.auditOpinion = auditOpinion;
	}
	public BigDecimal getNetSalesTurnover() {
		return netSalesTurnover;
	}
	public void setNetSalesTurnover(BigDecimal netSalesTurnover) {
		this.netSalesTurnover = netSalesTurnover;
	}
	public BigDecimal getSalesVariancePercentage() {
		return salesVariancePercentage;
	}
	public void setSalesVariancePercentage(BigDecimal salesVariancePercentage) {
		this.salesVariancePercentage = salesVariancePercentage;
	}
	public BigDecimal getTotalIndebtedness() {
		return totalIndebtedness;
	}
	public void setTotalIndebtedness(BigDecimal totalIndebtedness) {
		this.totalIndebtedness = totalIndebtedness;
	}
	public BigDecimal getInterestDueUnpaid() {
		return interestDueUnpaid;
	}
	public void setInterestDueUnpaid(BigDecimal interestDueUnpaid) {
		this.interestDueUnpaid = interestDueUnpaid;
	}
	public List<StatutoryDueDTO> getStatutoryDues() {
		return statutoryDues;
	}
	public void setStatutoryDues(List<StatutoryDueDTO> statutoryDues) {
		this.statutoryDues = statutoryDues;
	}
	public List<SalesBreakupDTO> getSalesBreakup() {
		return salesBreakup;
	}
	public void setSalesBreakup(List<SalesBreakupDTO> salesBreakup) {
		this.salesBreakup = salesBreakup;
	}
	public List<RelatedPartyTransactionDTO> getTransactions() {
		return transactions;
	}
	public void setTransactions(List<RelatedPartyTransactionDTO> transactions) {
		this.transactions = transactions;
	}
	public String getRiskStatus() {
		return riskStatus;
	}
	public void setRiskStatus(String riskStatus) {
		this.riskStatus = riskStatus;
	}
	public String getRatingNote() {
		return ratingNote;
	}
	public void setRatingNote(String ratingNote) {
		this.ratingNote = ratingNote;
	}
	
    
  
}
