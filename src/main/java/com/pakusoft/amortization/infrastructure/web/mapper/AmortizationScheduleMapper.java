package com.pakusoft.amortization.infrastructure.web.mapper;

import com.pakusoft.amortization.domain.model.AmortizationSchedule;
import com.pakusoft.amortization.infrastructure.web.dto.AmortizationRowResponse;
import com.pakusoft.amortization.infrastructure.web.dto.AmortizationScheduleResponse;

import java.util.List;

public class AmortizationScheduleMapper {

    public static AmortizationScheduleResponse toResponse(AmortizationSchedule schedule) {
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