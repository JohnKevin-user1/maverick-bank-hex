package com.hexaware.maverickbank.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "transactions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long transactionId;

	private String transactionType;

	private BigDecimal amount;

	private LocalDateTime transactionDate;

	private String remarks;

	@ManyToOne
	@JoinColumn(name = "from_account_id")
	private Account fromAccount;

	@ManyToOne
	@JoinColumn(name = "to_account_id")
	private Account toAccount;

}