package com.example.loan.dto;

import com.example.loan.model.LoanStatus;

public record LoanApplicationResponse(
        Long id,
        Double amount,
        Integer tenure,
        LoanStatus status,
        Double interestRate,
        Double maxLoanAmount,
        EmiDetailsResponse emiDetails
) {
}
