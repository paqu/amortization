package com.pakusoft.amortization.domain.model;


import java.math.BigDecimal;
import java.util.List;

public record AmortizationSchedule(
        List <AmortizationRow> rows


) {
    public BigDecimal totalInterest() {
        return rows.stream()
                .map(AmortizationRow::interestPayment)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    public BigDecimal totalPayments() {
        return rows.stream()
                .map(AmortizationRow::payment)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal totalPrincipal() {
        return rows.stream()
                .map(AmortizationRow::principalPayment)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal balanceAfter(int period) {
        return rows.get(period - 1).endingBalance();
    }

    public BigDecimal interestPaidUntil(int period) {
        return rows.stream()
                .limit(period)
                .map(AmortizationRow::interestPayment)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal principalPaidUntil(int period) {
        return rows.stream()
                .limit(period)
                .map(AmortizationRow::principalPayment)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public int periods() {
        return rows.size();
    }

    public int years() {
        return rows.size() / 12;
    }

    public AmortizationSummary summary() {
        return new AmortizationSummary(
                totalPrincipal(),
                totalInterest(),
                totalPayments()
        );
    }
}