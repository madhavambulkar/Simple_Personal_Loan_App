package com.example.loan.dto;

import java.util.List;

public record DashboardResponse(
        List<LoanApplicationResponse> loans
) {
}
