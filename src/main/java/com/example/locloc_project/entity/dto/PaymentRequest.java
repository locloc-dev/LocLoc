package com.example.locloc_project.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class PaymentRequest {

    private Long dealId;
    private Double amount;
}