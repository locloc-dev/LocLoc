package com.example.locloc_project.service.Impl;

import com.example.locloc_project.entity.Listing;
import com.example.locloc_project.entity.ListingFilter;
import com.example.locloc_project.entity.User;
import com.example.locloc_project.enums.ListingStatus;
import com.example.locloc_project.repository.ListingRepository;
import com.example.locloc_project.repository.UserRepository;
import com.example.locloc_project.service.ListingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ListingServiceImpl implements ListingService {

    private final ListingRepository listingRepository;
    private final UserRepository userRepository;

    @Override
    public Listing createListing(Listing listing, Long ownerId) {
        log.info("Creating listing for ownerId: {}", ownerId);

        User owner = userRepository.findById(ownerId)
                .orElseThrow(() -> new RuntimeException("Owner not found"));

        listing.setOwner(owner);
        listing.setStatus(ListingStatus.PENDING);

        Listing saved = listingRepository.save(listing);

        log.info("Listing created with id: {}", saved.getId());

        return saved;
    }

    @Override
    public Page<Listing> getApprovedListings(Pageable pageable) {
        log.debug("Fetching approved listings");
        return listingRepository.findByStatus(ListingStatus.APPROVED, pageable);
    }

    @Override
    public Listing approveListing(Long listingId) {
        log.info("Approving listing id: {}", listingId);

        Listing listing = listingRepository.findById(listingId)
                .orElseThrow(() -> new RuntimeException("Listing not found"));

        listing.setStatus(ListingStatus.APPROVED);

        return listingRepository.save(listing);
    }

    @Override
    public Listing rejectListing(Long listingId) {
        log.warn("Rejecting listing id: {}", listingId);

        Listing listing = listingRepository.findById(listingId)
                .orElseThrow(() -> new RuntimeException("Listing not found"));

        listing.setStatus(ListingStatus.REJECTED);

        return listingRepository.save(listing);
    }

    @Override
    public Page<Listing> searchListings(ListingFilter filter, Pageable pageable) {

        return listingRepository.searchListings(
                filter.minPrice(),
                filter.maxPrice(),
                filter.type(),
                filter.keyword(),
                filter.city(),
                pageable
        );
    }
}