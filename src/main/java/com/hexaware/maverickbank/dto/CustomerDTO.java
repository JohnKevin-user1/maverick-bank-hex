package com.hexaware.maverickbank.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CustomerDTO {

    private Integer customerId;

    @NotBlank(message = "Customer name is required")
    private String fullName;

    @NotBlank(message = "Gender is required")
    private String gender;

    @NotNull(message = "Date of Birth is required")
    private LocalDate dob;

    @NotBlank(message = "Aadhaar Number is required")
    @Pattern(regexp = "\\d{12}",
            message = "Aadhaar must be 12 digits")
    private String aadhaarNumber;

    @NotBlank(message = "PAN Number is required")
    @Pattern(
            regexp = "^[A-Z]{5}[0-9]{4}[A-Z]$",
            message = "Invalid PAN Number"
    )
    private String panNumber;

    @NotBlank(message = "Mobile Number is required")
    @Pattern(regexp = "\\d{10}",
            message = "Mobile number must be 10 digits")
    private String mobileNumber;

    @NotBlank(message = "Address is required")
    private String address;

    @NotNull(message = "User Id is required")
    private Integer userId;

}