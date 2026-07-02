package com.hexaware.maverickbank.dto;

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
public class EmployeeDTO {

    private Integer employeeId;

    @NotBlank(message = "Employee name is required")
    private String employeeName;

    @NotBlank(message = "Designation is required")
    private String designation;

    @NotBlank(message = "Contact number is required")
    @Pattern(regexp = "\\d{10}",
            message = "Contact number must be 10 digits")
    private String contactNumber;

    @NotNull(message = "User Id is required")
    private Integer userId;

}