package com.example.loanservice.service;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class EligibilityService {

    public List<String> validateEligibility(
            Integer creditScore,
            Integer age,
            Integer tenureMonths,
            BigDecimal emi,
            BigDecimal monthlyIncome) {

        List<String> reasons = new ArrayList<>();

        if (creditScore < 600) {
            reasons.add("CREDIT_SCORE_BELOW_THRESHOLD");
        }

        if (age + (tenureMonths / 12.0) > 65) {
            reasons.add("AGE_TENURE_LIMIT_EXCEEDED");
        }

        if (emi.compareTo(monthlyIncome.multiply(BigDecimal.valueOf(0.60))) > 0) {
            reasons.add("EMI_EXCEEDS_60_PERCENT");
        }

        if (emi.compareTo(monthlyIncome.multiply(BigDecimal.valueOf(0.50))) > 0) {
            reasons.add("EMI_EXCEEDS_50_PERCENT");
        }

        return reasons;
    }
}