package com.example.demo.dto;

import java.math.BigDecimal;

public class AccountDTO {

	private Long id;
	private String firstName;
	private String lastName;
	private BigDecimal plnAmount;
	private BigDecimal usdAmount;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public BigDecimal getPlnAmount() {
		return plnAmount;
	}

	public void setPlnAmount(BigDecimal plnAmount) {
		this.plnAmount = plnAmount;
	}

	public BigDecimal getUsdAmount() {
		return usdAmount;
	}

	public void setUsdAmount(BigDecimal usdAmount) {
		this.usdAmount = usdAmount;
	}
}


