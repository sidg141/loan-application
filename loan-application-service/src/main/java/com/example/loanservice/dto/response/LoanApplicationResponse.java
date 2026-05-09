package com.example.loanservice.dto.response;

import com.example.loanservice.domain.enums.ApplicationStatus;
import com.example.loanservice.domain.enums.RiskBand;
import lombok.Builder;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
@Builder
public class LoanApplicationResponse {

    private UUID applicationId;
    private ApplicationStatus status;
    private RiskBand riskBand;
    private LoanOfferResponse offer;
    private List<String> rejectionReasons;
}