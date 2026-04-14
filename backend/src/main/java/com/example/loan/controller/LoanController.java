package com.example.loan.controller;

import com.example.loan.dto.DashboardResponse;
import com.example.loan.dto.LoanApplicationRequest;
import com.example.loan.dto.LoanApplicationResponse;
import com.example.loan.security.UserPrincipal;
import com.example.loan.service.LoanService;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/loans")
public class LoanController {
    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @PostMapping("/apply")
    public LoanApplicationResponse apply(@Valid @RequestBody LoanApplicationRequest request,
                                         @AuthenticationPrincipal UserPrincipal principal) {
        return loanService.apply(request, principal);
    }

    @GetMapping("/dashboard")
    public DashboardResponse dashboard(@AuthenticationPrincipal UserPrincipal principal) {
        return loanService.dashboard(principal);
    }
}
