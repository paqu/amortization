package com.pakusoft.amortization.strategy;

import com.pakusoft.amortization.model.AmortizationRow;
import com.pakusoft.amortization.model.MortgageDetails;

import java.util.ArrayList;
import java.util.List;

public class DecreasingRateStrategy implements AmortizationStrategy {
    @Override
    public List<AmortizationRow> calculate(MortgageDetails md) {
        return new ArrayList<AmortizationRow>();
    }
}
