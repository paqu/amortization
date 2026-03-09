package com.pakusoft.amortization.application.port.in;

import com.pakusoft.amortization.domain.model.AmortizationSchedule;
import com.pakusoft.amortization.domain.model.LoanDetails;

import java.util.List;

public interface GenerateAmortizationScheduleUseCase {

    AmortizationSchedule generateSchedule(LoanDetails loanDetails);

}