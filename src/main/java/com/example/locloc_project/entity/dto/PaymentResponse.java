package com.example.locloc_project.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class PaymentResponse {

    private Long id;
    private Double amount;
    private String status;
}