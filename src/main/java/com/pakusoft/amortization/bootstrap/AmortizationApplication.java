package com.pakusoft.amortization.bootstrap;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;


@SpringBootApplication
@ComponentScan("com.pakusoft.amortization")
public class AmortizationApplication {
    public static void main(String[] args) {
        SpringApplication.run(AmortizationApplication.class, args);
    }
}