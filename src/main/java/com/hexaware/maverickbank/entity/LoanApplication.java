package com.hexaware.maverickbank.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "loan_applications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LoanApplication {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer applicationId;

	private BigDecimal requestedAmount;

	private String purpose;

	private LocalDateTime applicationDate;

	private String status;

	@ManyToOne
	@JoinColumn(name = "customer_id")
	private Customer customer;

	@ManyToOne
	@JoinColumn(name = "loan_type_id")
	private LoanType loanType;

	@ManyToOne
	@JoinColumn(name = "reviewed_by")
	private Employee reviewedBy;

}