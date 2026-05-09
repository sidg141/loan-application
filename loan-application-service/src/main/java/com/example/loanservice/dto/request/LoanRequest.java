package com.example.loanservice.dto.request;

import com.example.loanservice.domain.enums.LoanPurpose;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class LoanRequest {

    @DecimalMin("10000")
    @DecimalMax("5000000")
    private BigDecimal amount;

    @Min(6)
    @Max(360)
    private Integer tenureMonths;

    private LoanPurpose purpose;
}