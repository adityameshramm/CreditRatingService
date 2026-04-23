package com.comfin.company.dto;

import java.math.BigDecimal;

public class BalanceSheetDTO {

	// Assets (From Reported_Assets ra)
    private BigDecimal totalAssets;
    
    // Liabilities & Equity (From Reported_Liabilities_Equity rle)
    private BigDecimal totalEquityAndLiabilities;
    
    // Debt Info (From Indebtedness_Details id)
    // Renamed to match your SQL column 'id.total_indebtedness'
    private BigDecimal totalIndebtedness; 
    private BigDecimal interestDueUnpaid;
	public BigDecimal getTotalAssets() {
		return totalAssets;
	}
	public void setTotalAssets(BigDecimal totalAssets) {
		this.totalAssets = totalAssets;
	}
	public BigDecimal getTotalEquityAndLiabilities() {
		return totalEquityAndLiabilities;
	}
	public void setTotalEquityAndLiabilities(BigDecimal totalEquityAndLiabilities) {
		this.totalEquityAndLiabilities = totalEquityAndLiabilities;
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
}
    
    


