package com.example.loan.service;

import com.example.loan.dto.CreditScoreRequest;
import com.example.loan.dto.CreditScoreResponse;
import com.example.loan.model.EmploymentType;
import com.example.loan.model.RiskLevel;
import org.springframework.stereotype.Service;

@Service
public class CreditScoreService {
    public CreditScoreResponse calculate(CreditScoreRequest request) {
        int score = 300;

        if (request.income() > 50_000) {
            score += 200;
        } else if (request.income() > 30_000) {
            score += 100;
        }

        if (request.existingLoans() == 0) {
            score += 150;
        } else if (request.existingLoans() > 2) {
            score -= 100;
        }

        if (request.latePayments() == 0) {
            score += 200;
        } else {
            score -= request.latePayments() * 50;
        }

        if (request.employmentType() == EmploymentType.SALARIED) {
            score += 100;
        }

        score = Math.max(300, Math.min(900, score));
        double rate = interestRateForScore(score);
        RiskLevel riskLevel = riskLevelForScore(score);
        return new CreditScoreResponse(score, riskLevel, request.income() * 10, formatRate(rate));
    }

    public double interestRateForScore(int score) {
        if (score >= 750) {
            return 10.0;
        }
        if (score >= 600) {
            return 12.0;
        }
        return 15.0;
    }

    public RiskLevel riskLevelForScore(int score) {
        if (score >= 750) {
            return RiskLevel.LOW;
        }
        if (score >= 600) {
            return RiskLevel.MEDIUM;
        }
        return RiskLevel.HIGH;
    }

    public String formatRate(double rate) {
        return String.format("%.0f%%", rate);
    }
}
