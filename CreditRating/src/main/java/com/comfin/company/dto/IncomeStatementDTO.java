package com.comfin.company.dto;

import java.math.BigDecimal;

public class IncomeStatementDTO {
    
	private BigDecimal revenueFromOperations;
	private BigDecimal otherIncome;
	private BigDecimal totalRevenue;
	private BigDecimal pat; 
    private BigDecimal tangibleNetWorth;
    private BigDecimal ebitda;
    private BigDecimal netProfitAfterTax;
    private String analystComments;
	public BigDecimal getRevenueFromOperations() {
		return revenueFromOperations;
	}
	public void setRevenueFromOperations(BigDecimal revenueFromOperations) {
		this.revenueFromOperations = revenueFromOperations;
	}
	public BigDecimal getOtherIncome() {
		return otherIncome;
	}
	public void setOtherIncome(BigDecimal otherIncome) {
		this.otherIncome = otherIncome;
	}
	public BigDecimal getTotalRevenue() {
		return totalRevenue;
	}
	public void setTotalRevenue(BigDecimal totalRevenue) {
		this.totalRevenue = totalRevenue;
	}
	public BigDecimal getPat() {
		return pat;
	}
	public void setPat(BigDecimal pat) {
		this.pat = pat;
	}
	public BigDecimal getTangibleNetWorth() {
		return tangibleNetWorth;
	}
	public void setTangibleNetWorth(BigDecimal tangibleNetWorth) {
		this.tangibleNetWorth = tangibleNetWorth;
	}
	public BigDecimal getEbitda() {
		return ebitda;
	}
	public void setEbitda(BigDecimal ebitda) {
		this.ebitda = ebitda;
	}
	public BigDecimal getNetProfitAfterTax() {
		return netProfitAfterTax;
	}
	public void setNetProfitAfterTax(BigDecimal netProfitAfterTax) {
		this.netProfitAfterTax = netProfitAfterTax;
	}
	public String getAnalystComments() {
		return analystComments;
	}
	public void setAnalystComments(String analystComments) {
		this.analystComments = analystComments;
	}
    
  
    
    
}
