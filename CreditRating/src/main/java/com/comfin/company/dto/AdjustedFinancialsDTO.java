package com.comfin.company.dto;

import java.math.BigDecimal;

public class AdjustedFinancialsDTO {
	
	private BigDecimal pat;              // From caf.pat
    private BigDecimal tangibleNetWorth; // From caf.tangible_net_worth
    private BigDecimal ebitda;            // From caf.ebitda
    private String analystComments;      // For manual notes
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
	public String getAnalystComments() {
		return analystComments;
	}
	public void setAnalystComments(String analystComments) {
		this.analystComments = analystComments;
	}

}
