package com.example.locloc_project.service.Impl;

import com.example.locloc_project.entity.Deal;
import com.example.locloc_project.entity.Payment;
import com.example.locloc_project.entity.User;
import com.example.locloc_project.enums.DealStatus;
import com.example.locloc_project.enums.PaymentStatus;
import com.example.locloc_project.exception.ResourceNotFoundException;
import com.example.locloc_project.repository.DealRepository;
import com.example.locloc_project.repository.PaymentRepository;
import com.example.locloc_project.service.PaymentService;
import com.example.locloc_project.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final DealRepository dealRepository;
    private final UserService userService;

    @Override
    public Payment makePayment(Long dealId, Double amount) {
        log.info("Processing payment for dealId: {}", dealId);

        User currentUser = userService.getCurrentUser();

        Deal deal = dealRepository.findById(dealId)
                .orElseThrow(() -> new ResourceNotFoundException("Deal not found"));

        if (!deal.getRequest().getUser().getId().equals(currentUser.getId())) {
            log.error("Unauthorized payment attempt by user {}", currentUser.getId());
            throw new RuntimeException("You are not allowed to pay for this deal");
        }

        if (deal.getStatus() != DealStatus.CREATED) {
            log.error("Payment not allowed, deal status invalid");
            throw new RuntimeException("Deal is not valid for payment");
        }

        if (paymentRepository.findByDealId(dealId).isPresent()) {
            log.error("Payment already exists for this deal");
            throw new RuntimeException("Payment already done");
        }

        Payment payment = Payment.builder()
                .deal(deal)
                .amount(amount)
                .status(PaymentStatus.SUCCESS)
                .build();

        Payment saved = paymentRepository.save(payment);

        // mise à jour du deal
        deal.setStatus(DealStatus.PAID);
        dealRepository.save(deal);

        log.info("Payment successful for dealId: {}", dealId);

        return saved;
    }

    @Override
    public Payment getPaymentByDeal(Long dealId) {
        log.debug("Fetching payment for dealId: {}", dealId);

        return paymentRepository.findByDealId(dealId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
    }
}