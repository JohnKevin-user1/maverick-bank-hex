package com.hexaware.maverickbank.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AccountClosureRequestDTO {

	private Integer requestId;

	@NotBlank(message = "Reason is required")
	private String reason;

	private String status;

	private Integer accountId;

	private Integer customerId;

	private Integer reviewedBy;

}