package com.example.locloc_project.controller;

import com.example.locloc_project.entity.Deal;
import com.example.locloc_project.entity.dto.DealResponse;
import com.example.locloc_project.mapper.DealMapper;
import com.example.locloc_project.service.DealService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/deals")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Deal", description = "Operations related to deals")
public class DealController {

    private final DealService dealService;
    private final DealMapper dealMapper;

    @Operation(summary = "Create a deal from an accepted request")
    @ApiResponse(responseCode = "200", description = "Deal created successfully")
    @PostMapping("/{requestId}")
    public DealResponse createDeal(
            @Parameter(description = "ID of the request") @PathVariable Long requestId) {

        Deal deal = dealService.createDeal(requestId);
        return dealMapper.toResponse(deal);
    }

    @Operation(summary = "Get deal by request ID")
    @GetMapping("/request/{requestId}")
    public DealResponse getDealByRequest(
            @Parameter(description = "Request ID") @PathVariable Long requestId) {

        return dealMapper.toResponse(
                dealService.getDealByRequest(requestId)
        );
    }
}