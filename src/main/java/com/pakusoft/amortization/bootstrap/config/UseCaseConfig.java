package com.pakusoft.amortization.bootstrap.config;

import com.pakusoft.amortization.application.port.in.GenerateAmortizationScheduleUseCase;
import com.pakusoft.amortization.application.usecase.GenerateAmortizationSchedule;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfig {

    @Bean
    GenerateAmortizationScheduleUseCase generateSchedule() {
        return new GenerateAmortizationSchedule();
    }
}