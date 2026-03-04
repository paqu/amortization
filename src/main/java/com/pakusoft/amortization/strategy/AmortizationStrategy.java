package com.pakusoft.amortization.strategy;

import com.pakusoft.amortization.model.AmortizationRow;
import com.pakusoft.amortization.model.MortgageDetails;

import java.util.List;

public interface AmortizationStrategy {
    List<AmortizationRow> calculate(MortgageDetails md);
}
