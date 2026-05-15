package com.example.locloc_project.controller;

import com.example.locloc_project.enums.ListingType;
import com.example.locloc_project.filter.ListingFilter;
import com.example.locloc_project.entity.dto.ListingRequest;
import com.example.locloc_project.entity.dto.ListingResponse;
import com.example.locloc_project.service.ListingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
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

    // OWNER

    @Operation(summary = "Create a new listing (OWNER only)")
    @PostMapping
    @PreAuthorize("hasRole('OWNER')")
    public ResponseEntity<ListingResponse> createListing(
            @Valid @RequestBody ListingRequest request,
            // a modifier apres la mis en place de spring security
            @RequestParam Long ownerId) {
        return ResponseEntity.ok(listingService.createListing(request, ownerId));
    }

    @Operation(summary = "Update an existing listing (OWNER only)")
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('OWNER')")
    public ResponseEntity<ListingResponse> updateListing(
            @PathVariable Long id,
            @Valid @RequestBody ListingRequest request,
            @RequestParam Long ownerId) {
        return ResponseEntity.ok(listingService.updateListing(id, request, ownerId));
    }

    @Operation(summary = "Submit a listing for review (OWNER only)")
    @PatchMapping("/{id}/submit")
    @PreAuthorize("hasRole('OWNER')")
    public ResponseEntity<ListingResponse> submitListing(
            @PathVariable Long id,
            @RequestParam Long ownerId) {
        return ResponseEntity.ok(listingService.submitListing(id, ownerId));
    }

    @Operation(summary = "Delete a listing (OWNER only)")
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('OWNER')")
    public ResponseEntity<Void> deleteListing(
            @PathVariable Long id,
            @RequestParam Long ownerId) {
        listingService.deleteListing(id, ownerId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/my")
    @PreAuthorize("hasRole('OWNER')")
    public ResponseEntity<List<ListingResponse>> getMyListings(
            @RequestParam Long ownerId) {
        return ResponseEntity.ok(listingService.getMyListings(ownerId));
    }

    // ADMIN
    @Operation(summary = "Get all pending listings with pagination (ADMIN only)")
    @GetMapping("/pending")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Page<ListingResponse>> getPendingListings(Pageable pageable) {
        return ResponseEntity.ok(listingService.getPendingListings(pageable));
    }

    @Operation(summary = "Approve a listing (ADMIN only)")
    @PatchMapping("/{id}/approve")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ListingResponse> approveListing(@PathVariable Long id) {
        return ResponseEntity.ok(listingService.approveListing(id));
    }

    @Operation(summary = "Reject a listing (ADMIN only)")
    @PatchMapping("/{id}/reject")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ListingResponse> rejectListing(@PathVariable Long id) {
        return ResponseEntity.ok(listingService.rejectListing(id));
    }

    // TENANT + PUBLIC
    @Operation(summary = "Search listings with filters and pagination")
    @GetMapping("/search")
    public ResponseEntity<Page<ListingResponse>> searchListings(
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) ListingType type,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String city,
            Pageable pageable) {

        ListingFilter filter = new ListingFilter(minPrice, maxPrice, type, keyword, city);
        return ResponseEntity.ok(listingService.searchListings(filter, pageable));
    }

    @Operation(summary = "Get listing details by ID")
    @GetMapping("/{id}")
    public ResponseEntity<ListingResponse> getListingById(@PathVariable Long id) {
        return ResponseEntity.ok(listingService.getListingById(id));
    }

}