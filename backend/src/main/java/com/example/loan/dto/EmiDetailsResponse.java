package com.example.loan.dto;

public record EmiDetailsResponse(
        Long id,
        Double emiAmount,
        Integer tenure
) {
}
