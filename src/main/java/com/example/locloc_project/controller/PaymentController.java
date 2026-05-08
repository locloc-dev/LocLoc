package com.example.locloc_project.controller;

import com.example.locloc_project.entity.Payment;
import com.example.locloc_project.entity.dto.PaymentRequest;
import com.example.locloc_project.entity.dto.PaymentResponse;
import com.example.locloc_project.mapper.PaymentMapper;
import com.example.locloc_project.service.PaymentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Payment", description = "Payment operations")
public class PaymentController {

    private final PaymentService paymentService;
    private final PaymentMapper paymentMapper;

    @Operation(summary = "Make payment for a deal")
    @PostMapping
    public PaymentResponse makePayment(
            @Valid @RequestBody PaymentRequest request) {

        Payment payment = paymentService.makePayment(
                request.getDealId(),
                request.getAmount()
        );

        return paymentMapper.toResponse(payment);
    }

    @Operation(summary = "Get payment by deal ID")
    @GetMapping("/deal/{dealId}")
    public PaymentResponse getPayment(@PathVariable Long dealId) {

        return paymentMapper.toResponse(
                paymentService.getPaymentByDeal(dealId)
        );
    }
}