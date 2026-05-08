package com.example.locloc_project.controller;

import com.example.locloc_project.entity.Request;
import com.example.locloc_project.entity.User;
import com.example.locloc_project.entity.dto.RequestCreateDTO;
import com.example.locloc_project.entity.dto.RequestResponse;
import com.example.locloc_project.enums.RequestType;
import com.example.locloc_project.mapper.RequestMapper;
import com.example.locloc_project.service.RequestService;
import com.example.locloc_project.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/requests")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Request", description = "Request operations")
public class RequestController {

    private final RequestService requestService;
    private final UserService userService;
    private final RequestMapper requestMapper;

    @Operation(summary = "Create a request (USER only)")
    @PostMapping
    @PreAuthorize("hasRole('USER')")
    public RequestResponse createRequest(
            @Valid @RequestBody RequestCreateDTO dto) {

        return requestMapper.toResponse(
                requestService.createRequest(
                        dto.getListingId(),
                        RequestType.valueOf(dto.getType()),
                        dto.getMessage()
                )
        );
    }

    @Operation(summary = "Get current user requests")
    @GetMapping("/me")
    public Page<RequestResponse> getMyRequests(Pageable pageable) {

        User currentUser = userService.getCurrentUser();

        return requestService.getRequestsByUser(currentUser.getId(), pageable)
                .map(requestMapper::toResponse);
    }

    @Operation(summary = "Get requests for a listing")
    @GetMapping("/listing/{listingId}")
    public Page<RequestResponse> getListingRequests(
            @PathVariable Long listingId,
            Pageable pageable) {

        return requestService.getRequestsByListing(listingId, pageable)
                .map(requestMapper::toResponse);
    }

    @Operation(summary = "Accept a request (OWNER only)")
    @PutMapping("/{id}/accept")
    @PreAuthorize("hasRole('OWNER')")
    public RequestResponse accept(@PathVariable Long id) {

        return requestMapper.toResponse(
                requestService.acceptRequest(id)
        );
    }

    @Operation(summary = "Reject a request (OWNER only)")
    @PutMapping("/{id}/reject")
    @PreAuthorize("hasRole('OWNER')")
    public RequestResponse reject(@PathVariable Long id) {

        return requestMapper.toResponse(
                requestService.rejectRequest(id)
        );
    }
}