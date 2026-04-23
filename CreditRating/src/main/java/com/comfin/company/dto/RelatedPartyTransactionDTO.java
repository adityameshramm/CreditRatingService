package com.comfin.company.dto;

import java.math.BigDecimal;

public class RelatedPartyTransactionDTO {
	
	private Long rptId;
    private String relatedPartyName;
    private String relationshipType;      // e.g., Subsidiary, Associate, Key Management Personnel
    private String transactionType;       // e.g., Loan, Guarantee, Purchase of Assets
    private BigDecimal transactionValue;
    private BigDecimal outstandingBalance;
    private Boolean isAtArmsLength;       // Critical for Credit Compliance
	public Long getRptId() {
		return rptId;
	}
	public void setRptId(Long rptId) {
		this.rptId = rptId;
	}
	public String getRelatedPartyName() {
		return relatedPartyName;
	}
	public void setRelatedPartyName(String relatedPartyName) {
		this.relatedPartyName = relatedPartyName;
	}
	public String getRelationshipType() {
		return relationshipType;
	}
	public void setRelationshipType(String relationshipType) {
		this.relationshipType = relationshipType;
	}
	public String getTransactionType() {
		return transactionType;
	}
	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}
	public BigDecimal getTransactionValue() {
		return transactionValue;
	}
	public void setTransactionValue(BigDecimal transactionValue) {
		this.transactionValue = transactionValue;
	}
	public BigDecimal getOutstandingBalance() {
		return outstandingBalance;
	}
	public void setOutstandingBalance(BigDecimal outstandingBalance) {
		this.outstandingBalance = outstandingBalance;
	}
	public Boolean getIsAtArmsLength() {
		return isAtArmsLength;
	}
	public void setIsAtArmsLength(Boolean isAtArmsLength) {
		this.isAtArmsLength = isAtArmsLength;
	}
    
    

}
