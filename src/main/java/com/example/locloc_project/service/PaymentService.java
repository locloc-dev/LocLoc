package com.example.locloc_project.service;

import com.example.locloc_project.entity.Payment;

public interface PaymentService {

    Payment makePayment(Long dealId, Double amount);

    Payment getPaymentByDeal(Long dealId);
}