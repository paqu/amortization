package com.pakusoft.amortization.application.port.in;

import com.pakusoft.amortization.domain.model.AmortizationRow;
import com.pakusoft.amortization.domain.model.LoanDetails;

import java.util.List;

public interface GenerateAmortizationScheduleUseCase {

    List<AmortizationRow> generateSchedule(LoanDetails loanDetails);

}