package com.example.loanservice.service;

import com.example.loanservice.domain.enums.RiskBand;
import org.springframework.stereotype.Service;

@Service
public class RiskAssessmentService {

    public RiskBand getRiskBand(Integer creditScore) {

        if (creditScore >= 750) {
            return RiskBand.LOW;
        }

        if (creditScore >= 650) {
            return RiskBand.MEDIUM;
        }

        return RiskBand.HIGH;
    }
}