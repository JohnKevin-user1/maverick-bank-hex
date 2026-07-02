package com.hexaware.maverickbank.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LoanTypeDTO {

	private Integer loanTypeId;

	@NotBlank(message = "Loan Name is required")
	private String loanName;

	@DecimalMin(value = "0.1")
	private BigDecimal interestRate;

	@DecimalMin(value = "1000")
	private BigDecimal maxAmount;

	private Integer tenureMonths;

}