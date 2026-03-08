package com.pakusoft.amortization.domain.model;


import com.pakusoft.amortization.strategy.*;

public enum AmortizationType {
    ANNUITY(new AnnuityAmortizationStrategy()),
    LINEAR(new LinearAmortizationStrategy());

    private final AmortizationStrategy strategy;

    AmortizationType(AmortizationStrategy strategy) {
        this.strategy = strategy;
    }

    public AmortizationStrategy getStrategy() {
        return strategy;
    }
}
