package com.hexaware.maverickbank.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "beneficiaries")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Beneficiary {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer beneficiaryId;

	private String beneficiaryName;

	private String accountNumber;

	private String bankName;

	private String branchName;

	private String ifscCode;

	@ManyToOne
	@JoinColumn(name = "customer_id")
	private Customer customer;

}