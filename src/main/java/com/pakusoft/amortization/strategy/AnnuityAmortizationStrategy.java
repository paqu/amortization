package com.pakusoft.amortization.strategy;

import com.pakusoft.amortization.model.AmortizationRow;
import com.pakusoft.amortization.model.MortgageDetails;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;



public class AnnuityAmortizationStrategy implements AmortizationStrategy {
    @Override
    public List<AmortizationRow> generateAmortizationSchedule(BigDecimal principal, BigDecimal annualRate, int termInYear) {
        return null;
    }
}

