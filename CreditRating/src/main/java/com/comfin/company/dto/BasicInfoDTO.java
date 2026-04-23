package com.comfin.company.dto;

public class BasicInfoDTO {

	public String getCin() {
		return cin;
	}
	public void setCin(String cin) {
		this.cin = cin;
	}
	public String getListingDetails() {
		return listingDetails;
	}
	public void setListingDetails(String listingDetails) {
		this.listingDetails = listingDetails;
	}
	public String getRegistrationAddress() {
		return registrationAddress;
	}
	public void setRegistrationAddress(String registrationAddress) {
		this.registrationAddress = registrationAddress;
	}
	private String cin;
    private String listingDetails;
    private String registrationAddress;
}
