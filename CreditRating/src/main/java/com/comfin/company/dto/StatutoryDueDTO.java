package com.comfin.company.dto;

import java.math.BigDecimal;

public class StatutoryDueDTO {
	
	private Long dueId;
    private String statuteName;             // e.g., "Income Tax", "GST"
    private BigDecimal undisputedAmount;
    private BigDecimal disputedAmount;
    private String forumWherePending;       // e.g., "High Court", "CIT Appeals"
    private String periodToWhichItRelates;  // e.g., "FY 2023-24"
	public Long getDueId() {
		return dueId;
	}
	public void setDueId(Long dueId) {
		this.dueId = dueId;
	}
	public String getStatuteName() {
		return statuteName;
	}
	public void setStatuteName(String statuteName) {
		this.statuteName = statuteName;
	}
	public BigDecimal getUndisputedAmount() {
		return undisputedAmount;
	}
	public void setUndisputedAmount(BigDecimal undisputedAmount) {
		this.undisputedAmount = undisputedAmount;
	}
	public BigDecimal getDisputedAmount() {
		return disputedAmount;
	}
	public void setDisputedAmount(BigDecimal disputedAmount) {
		this.disputedAmount = disputedAmount;
	}
	public String getForumWherePending() {
		return forumWherePending;
	}
	public void setForumWherePending(String forumWherePending) {
		this.forumWherePending = forumWherePending;
	}
	public String getPeriodToWhichItRelates() {
		return periodToWhichItRelates;
	}
	public void setPeriodToWhichItRelates(String periodToWhichItRelates) {
		this.periodToWhichItRelates = periodToWhichItRelates;
	}
}
