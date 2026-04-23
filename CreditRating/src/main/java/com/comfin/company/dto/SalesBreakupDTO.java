package com.comfin.company.dto;

import java.math.BigDecimal;

public class SalesBreakupDTO {
	
private Long salesId;
    
    // Domestic Buckets
    private BigDecimal domesticManufactured;
    private BigDecimal domesticTraded;
    private BigDecimal domesticServices;
    private BigDecimal domesticTotal;
    
    // Export Buckets
    private BigDecimal exportManufactured;
    private BigDecimal exportTraded;
    private BigDecimal exportServices;
    private BigDecimal exportTotal;
    
    // Calculated field for the API response
    private BigDecimal grandTotal;

	public Long getSalesId() {
		return salesId;
	}

	public void setSalesId(Long salesId) {
		this.salesId = salesId;
	}

	public BigDecimal getDomesticManufactured() {
		return domesticManufactured;
	}

	public void setDomesticManufactured(BigDecimal domesticManufactured) {
		this.domesticManufactured = domesticManufactured;
	}

	public BigDecimal getDomesticTraded() {
		return domesticTraded;
	}

	public void setDomesticTraded(BigDecimal domesticTraded) {
		this.domesticTraded = domesticTraded;
	}

	public BigDecimal getDomesticServices() {
		return domesticServices;
	}

	public void setDomesticServices(BigDecimal domesticServices) {
		this.domesticServices = domesticServices;
	}

	public BigDecimal getDomesticTotal() {
		return domesticTotal;
	}

	public void setDomesticTotal(BigDecimal domesticTotal) {
		this.domesticTotal = domesticTotal;
	}

	public BigDecimal getExportManufactured() {
		return exportManufactured;
	}

	public void setExportManufactured(BigDecimal exportManufactured) {
		this.exportManufactured = exportManufactured;
	}

	public BigDecimal getExportTraded() {
		return exportTraded;
	}

	public void setExportTraded(BigDecimal exportTraded) {
		this.exportTraded = exportTraded;
	}

	public BigDecimal getExportServices() {
		return exportServices;
	}

	public void setExportServices(BigDecimal exportServices) {
		this.exportServices = exportServices;
	}

	public BigDecimal getExportTotal() {
		return exportTotal;
	}

	public void setExportTotal(BigDecimal exportTotal) {
		this.exportTotal = exportTotal;
	}

	public BigDecimal getGrandTotal() {
		return grandTotal;
	}

	public void setGrandTotal(BigDecimal grandTotal) {
		this.grandTotal = grandTotal;
	}
    


}
