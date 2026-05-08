package com.example.locloc_project.controller;

import com.example.locloc_project.entity.Listing;
import com.example.locloc_project.entity.ListingFilter;
import com.example.locloc_project.entity.User;
import com.example.locloc_project.entity.dto.ListingRequest;
import com.example.locloc_project.entity.dto.ListingResponse;
import com.example.locloc_project.mapper.ListingMapper;
import com.example.locloc_project.service.ListingService;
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
@RequestMapping("/listings")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Listing", description = "Listing management APIs")
public class ListingController {

    private final ListingService listingService;
    private final UserService userService;
    private final ListingMapper listingMapper;

    @Operation(summary = "Create a new listing (OWNER only)")
    @PostMapping
    @PreAuthorize("hasRole('OWNER')")
    public ListingResponse createListing(
            @Valid @RequestBody ListingRequest request) {

        User currentUser = userService.getCurrentUser();
        Listing listing = listingMapper.toEntity(request);

        return listingMapper.toResponse(
                listingService.createListing(listing, currentUser.getId())
        );
    }

    @Operation(summary = "Get all approved listings with pagination")
    @GetMapping
    public Page<ListingResponse> getApprovedListings(Pageable pageable) {
        return listingService.getApprovedListings(pageable)
                .map(listingMapper::toResponse);
    }

    @Operation(summary = "Approve a listing (ADMIN only)")
    @PutMapping("/{id}/approve")
    @PreAuthorize("hasRole('ADMIN')")
    public ListingResponse approve(@PathVariable Long id) {
        return listingMapper.toResponse(
                listingService.approveListing(id)
        );
    }

    @Operation(summary = "Reject a listing (ADMIN only)")
    @PutMapping("/{id}/reject")
    @PreAuthorize("hasRole('ADMIN')")
    public ListingResponse reject(@PathVariable Long id) {
        return listingMapper.toResponse(
                listingService.rejectListing(id)
        );
    }

    @Operation(summary = "Search listings with filters and pagination")
    @GetMapping("/search")
    public Page<ListingResponse> searchListings(
            @ModelAttribute ListingFilter filter,
            Pageable pageable) {

        return listingService.searchListings(filter, pageable)
                .map(listingMapper::toResponse);
    }
}