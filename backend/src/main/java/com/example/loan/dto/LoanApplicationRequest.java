package com.example.loan.dto;

import com.example.loan.model.EmploymentType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record LoanApplicationRequest(
        @NotNull @Min(1) Double amount,
        @NotNull @Min(1) Integer tenure,
        @NotNull @Min(0) Double income,
        @NotNull @Min(0) Integer existingLoans,
        @NotNull @Min(0) Integer latePayments,
        @NotNull EmploymentType employmentType
) {
}
