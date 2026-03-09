package com.pakusoft.amortization.domain.model;


import java.util.List;

public record AmortizationSchedule(
        List <AmortizationRow> rows
) {}