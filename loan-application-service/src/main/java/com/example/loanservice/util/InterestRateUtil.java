package com.example.loanservice.util;

import com.example.loanservice.domain.enums.EmploymentType;
import com.example.loanservice.domain.enums.RiskBand;

import java.math.BigDecimal;

public class InterestRateUtil {

    public static BigDecimal calculateInterestRate(
            RiskBand riskBand,
            EmploymentType employmentType,
            BigDecimal loanAmount) {

        BigDecimal rate = BigDecimal.valueOf(12);

        switch (riskBand) {
            case MEDIUM -> rate = rate.add(BigDecimal.valueOf(1.5));
            case HIGH -> rate = rate.add(BigDecimal.valueOf(3));
        }

        if (employmentType == EmploymentType.SELF_EMPLOYED) {
            rate = rate.add(BigDecimal.ONE);
        }

        if (loanAmount.compareTo(BigDecimal.valueOf(1_000_000)) > 0) {
            rate = rate.add(BigDecimal.valueOf(0.5));
        }

        return rate;
    }
}