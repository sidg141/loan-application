package com.example.loanservice.dto.request;

import com.example.loanservice.domain.enums.EmploymentType;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ApplicantRequest {

    @NotBlank
    private String name;

    @Min(21)
    @Max(60)
    private Integer age;

    @DecimalMin("0.01")
    private BigDecimal monthlyIncome;

    private EmploymentType employmentType;

    @Min(300)
    @Max(900)
    private Integer creditScore;
}