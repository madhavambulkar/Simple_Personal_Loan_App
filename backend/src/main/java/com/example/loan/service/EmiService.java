package com.example.loan.service;

import org.springframework.stereotype.Service;

@Service
public class EmiService {
    public double calculateEmi(double principal, double annualInterestRate, int tenureMonths) {
        double monthlyRate = annualInterestRate / 12 / 100;
        if (monthlyRate == 0) {
            return principal / tenureMonths;
        }
        double power = Math.pow(1 + monthlyRate, tenureMonths);
        double emi = (principal * monthlyRate * power) / (power - 1);
        return Math.round(emi * 100.0) / 100.0;
    }
}
