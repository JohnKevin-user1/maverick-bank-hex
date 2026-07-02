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
public class TransactionDTO {

    private Long transactionId;

    @NotBlank(message = "Transaction Type is required")
    private String transactionType;

    @NotNull(message = "Amount is required")
    @DecimalMin(value = "1.0", message = "Amount must be greater than or equal to 1")
    private BigDecimal amount;

    @NotBlank(message = "Remarks are required")
    private String remarks;

    @NotNull(message = "From Account Id is required")
    private Integer fromAccountId;

    @NotNull(message = "To Account Id is required")
    private Integer toAccountId;

}