package com.pakusoft.amortization.domain.model;


import com.pakusoft.amortization.domain.strategy.AmortizationStrategy;
import com.pakusoft.amortization.domain.strategy.AnnuityAmortizationStrategy;
import com.pakusoft.amortization.domain.strategy.LinearAmortizationStrategy;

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
