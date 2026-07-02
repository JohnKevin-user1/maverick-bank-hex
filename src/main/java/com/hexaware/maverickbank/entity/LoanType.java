package com.hexaware.maverickbank.entity;

import java.math.BigDecimal;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "loan_types")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LoanType {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer loanTypeId;

	private String loanName;

	private BigDecimal interestRate;

	private BigDecimal maxAmount;

	private Integer tenureMonths;

}