package com.example.locloc_project.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class PaymentRequest {

    private Long dealId;
    private Double amount;
}