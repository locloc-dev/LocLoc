package com.example.locloc_project.repository;

import com.example.locloc_project.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    Optional<Payment> findByDealId(Long dealId);
}