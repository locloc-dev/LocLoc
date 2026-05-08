package com.example.locloc_project.mapper;

import com.example.locloc_project.entity.Payment;
import com.example.locloc_project.entity.dto.PaymentResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PaymentMapper {

    PaymentResponse toResponse(Payment payment);
}