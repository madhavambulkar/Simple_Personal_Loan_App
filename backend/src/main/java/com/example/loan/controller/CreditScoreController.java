package com.example.loan.controller;

import com.example.loan.dto.CreditScoreRequest;
import com.example.loan.dto.CreditScoreResponse;
import com.example.loan.service.CreditScoreService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/credit-score")
public class CreditScoreController {
    private final CreditScoreService creditScoreService;

    public CreditScoreController(CreditScoreService creditScoreService) {
        this.creditScoreService = creditScoreService;
    }

    @PostMapping("/calculate")
    public CreditScoreResponse calculate(@Valid @RequestBody CreditScoreRequest request) {
        return creditScoreService.calculate(request);
    }
}
