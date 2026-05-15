package com.example.locloc_project.service;

import com.example.locloc_project.filter.ListingFilter;
import com.example.locloc_project.entity.dto.ListingRequest;
import com.example.locloc_project.entity.dto.ListingResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ListingService {

    // Owner
    ListingResponse createListing(ListingRequest listing, Long ownerId);
    ListingResponse updateListing(Long id, ListingRequest request, Long ownerId);
    ListingResponse submitListing(Long id, Long ownerId);
    void deleteListing(Long id, Long ownerId);
    List<ListingResponse> getMyListings(Long ownerId);

    // ADMIN
    Page<ListingResponse> getPendingListings(Pageable pageable);
    ListingResponse approveListing(Long id);
    ListingResponse rejectListing(Long id);
    ListingResponse markAsRented(Long id);

    // TENANT + PUBLIC
    Page<ListingResponse> searchListings(ListingFilter filter, Pageable pageable);
    ListingResponse getListingById(Long id);

}