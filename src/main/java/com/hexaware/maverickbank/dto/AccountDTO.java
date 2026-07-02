package com.hexaware.maverickbank.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AccountDTO {

    private Integer accountId;

    @NotBlank(message = "Account Number is required")
    private String accountNumber;

    @NotBlank(message = "Account Type is required")
    private String accountType;

    @NotBlank(message = "Account Status is required")
    private String status;

    @NotNull(message = "Balance is required")
    @DecimalMin(value = "0.0", message = "Balance cannot be negative")
    private BigDecimal balance;

    @NotNull(message = "Customer Id is required")
    private Integer customerId;

    @NotNull(message = "Branch Id is required")
    private Integer branchId;

}