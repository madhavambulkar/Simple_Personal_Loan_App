package com.example.loan.dto;

import com.example.loan.model.RiskLevel;

public record CreditScoreResponse(
        Integer creditScore,
        RiskLevel riskLevel,
        Double eligibleLoanAmount,
        String interestRate
) {
}
