package com.comfin.company.dto;

public class FinancialSummaryDTO {

	    private Integer year;
	    public Integer getYear() {
			return year;
		}
		public void setYear(Integer year) {
			this.year = year;
		}
		public Double getRevenue() {
			return revenue;
		}
		public void setRevenue(Double revenue) {
			this.revenue = revenue;
		}
		public Double getEbitda() {
			return ebitda;
		}
		public void setEbitda(Double ebitda) {
			this.ebitda = ebitda;
		}
		public Double getNetProfit() {
			return netProfit;
		}
		public void setNetProfit(Double netProfit) {
			this.netProfit = netProfit;
		}
		public Double getDebtEquity() {
			return debtEquity;
		}
		public void setDebtEquity(Double debtEquity) {
			this.debtEquity = debtEquity;
		}
		private Double revenue;
	    private Double ebitda;
	    private Double netProfit;
	    private Double debtEquity;
}
