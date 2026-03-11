package com.pakusoft.amortization.infrastructure.web.dto;

import com.pakusoft.amortization.domain.model.AmortizationSchedule;

import java.util.List;

public record AmortizationScheduleResponse(
        List<AmortizationRowResponse> rows
) {
    public static AmortizationScheduleResponse from(AmortizationSchedule schedule) {
        List<AmortizationRowResponse> rows = schedule.rows().stream()
                .map(r -> new AmortizationRowResponse(
                        r.period(),
                        r.beginningBalance(),
                        r.payment(),
                        r.principalPayment(),
                        r.interestPayment(),
                        r.endingBalance()
                ))
                .toList();
        return new AmortizationScheduleResponse(rows);
    }
}
