package com.example.locloc_project.service;

import com.example.locloc_project.entity.Listing;
import com.example.locloc_project.entity.ListingFilter;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ListingService {

    Listing createListing(Listing listing, Long ownerId);

    Page<Listing> getApprovedListings(Pageable pageable);

    Listing approveListing(Long listingId);

    Listing rejectListing(Long listingId);

    Page<Listing> searchListings(ListingFilter filter, Pageable pageable);
}