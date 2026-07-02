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
public class LoanApplicationDTO {

    private Integer applicationId;

    @DecimalMin(value = "1000")
    private BigDecimal requestedAmount;

    @NotBlank
    private String purpose;

    private String status;

    private Integer customerId;

    private Integer loanTypeId;

}