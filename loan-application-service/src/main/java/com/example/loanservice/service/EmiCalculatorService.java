package com.example.loanservice.service;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

@Service
public class EmiCalculatorService {

    public BigDecimal calculateEmi(BigDecimal principal,
                                   BigDecimal annualRate,
                                   int tenureMonths) {

        BigDecimal monthlyRate = annualRate
                .divide(BigDecimal.valueOf(1200), 10, RoundingMode.HALF_UP);

        BigDecimal onePlusR = BigDecimal.ONE.add(monthlyRate);

        BigDecimal numerator = principal
                .multiply(monthlyRate)
                .multiply(onePlusR.pow(tenureMonths, MathContext.DECIMAL128));

        BigDecimal denominator = onePlusR
                .pow(tenureMonths, MathContext.DECIMAL128)
                .subtract(BigDecimal.ONE);

        return numerator.divide(denominator, 2, RoundingMode.HALF_UP);
    }
}