package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import java.math.BigDecimal;

public class CreateAccountRequest {

	@NotBlank
	private String firstName;

	@NotBlank
	private String lastName;

	@NotNull
	@PositiveOrZero
	private BigDecimal plnAmount;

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
}


