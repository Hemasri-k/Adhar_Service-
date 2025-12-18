package com.example.demo.dto;

public class AadharDTO {
	
	
	private String city;
	
	private String aadharNumber;

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getAadharNumber() {
		return aadharNumber;
	}

	public void setAadharNumber(String aadharNumber) {
		this.aadharNumber = aadharNumber;
	}

	@Override
	public String toString() {
		return "AadharDTO [city=" + city + ", aadharNumber=" + aadharNumber + "]";
	}
	
	

}
