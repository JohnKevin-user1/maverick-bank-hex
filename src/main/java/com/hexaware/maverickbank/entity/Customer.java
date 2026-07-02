package com.hexaware.maverickbank.entity;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "customers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Customer {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer customerId;

	@Column(nullable = false)
	private String fullName;

	private String gender;

	private LocalDate dob;

	@Column(unique = true)
	private String aadhaarNumber;

	@Column(unique = true)
	private String panNumber;

	@Column(unique = true)
	private String mobileNumber;

	private String address;

	@OneToOne
	@JoinColumn(name = "user_id")
	private User user;

}
