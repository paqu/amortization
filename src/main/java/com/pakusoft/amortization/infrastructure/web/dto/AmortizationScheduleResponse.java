package com.pakusoft.amortization.infrastructure.web.dto;

import java.util.List;

public record AmortizationScheduleResponse(
        List<AmortizationRowResponse> rows
) {
}
