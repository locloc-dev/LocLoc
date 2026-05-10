package com.example.locloc_project.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class PaymentResponse {

    private Long id;
    private Double amount;
    private String status;
}