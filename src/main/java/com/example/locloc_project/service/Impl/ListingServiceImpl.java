package com.example.locloc_project.service.Impl;

import com.example.locloc_project.dto.ListingRequest;
import com.example.locloc_project.dto.ListingResponse;
import com.example.locloc_project.entity.Listing;
import com.example.locloc_project.entity.Property;
import com.example.locloc_project.exception.ResourceNotFoundException;
import com.example.locloc_project.filter.ListingFilter;
import com.example.locloc_project.enums.ListingStatus;
import com.example.locloc_project.mapper.ListingMapper;
import com.example.locloc_project.repository.ListingRepository;
import com.example.locloc_project.repository.PropertyRepository;
import com.example.locloc_project.service.ListingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ListingServiceImpl implements ListingService {

    private final ListingRepository listingRepository;
    private final PropertyRepository propertyRepository;
    private final ListingMapper listingMapper;

    // OWNER
    @Override
    public ListingResponse createListing(ListingRequest request, Long ownerId) {
        log.info("Creating listing for ownerId: {}", ownerId);

        Property property = propertyRepository.findById(request.getPropertyId())
                .orElseThrow(() -> new ResourceNotFoundException("Property not found"));

        if (!property.getOwner().getId().equals(ownerId)) {
            throw new ResourceNotFoundException ("You don't own this property");
        }

        Listing listing = Listing.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .price(request.getPrice())
                .type(request.getType())
                .status(ListingStatus.DRAFT)
                .property(property)
                .build();

        return listingMapper.toResponse(listingRepository.save(listing));
    }

    @Override
    public ListingResponse updateListing(Long id, ListingRequest request, Long ownerId) {
        Listing listing = listingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException ("Listing not found"));

        if (!listing.getProperty().getOwner().getId().equals(ownerId)) {
            throw new ResourceNotFoundException ("You don't own this listing");
        } else if (listing.getStatus() != ListingStatus.DRAFT) {
            throw new ResourceNotFoundException ("Only DRAFT listings can be updated");
        }

        listing.setTitle(request.getTitle());
        listing.setPrice(request.getPrice());
        listing.setType(request.getType());
        listing.setStatus(ListingStatus.DRAFT);
        listing.setDescription(request.getDescription());

        return listingMapper.toResponse(listingRepository.save(listing));
    }

    @Override
    public ListingResponse submitListing(Long id, Long ownerId) {
        Listing listing = listingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException ("Listing not found"));

        if (!listing.getProperty().getOwner().getId().equals(ownerId)) {
            throw new ResourceNotFoundException ("You don't own this listing");
        }

        if (listing.getStatus() != ListingStatus.DRAFT) {
            throw new ResourceNotFoundException ("Only DRAFT listings can be submitted");
        }

        listing.setStatus(ListingStatus.PENDING);
        listing.setSubmittedAt(LocalDateTime.now());

        return listingMapper.toResponse(listingRepository.save(listing));
    }

    @Override
    public List<ListingResponse> getMyListings(Long ownerId) {
        return listingRepository.findByPropertyOwnerId(ownerId)
                .stream()
                .map(listingMapper::toResponse)
                .toList();
    }

    @Override
    public void deleteListing(Long id, Long ownerId) {
        Listing listing = listingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException ("Listing not found"));

        if (!listing.getProperty().getOwner().getId().equals(ownerId)) {
            throw new ResourceNotFoundException ("You don't own this listing");
        }

        listingRepository.delete(listing);
    }

    // ADMIN
    @Override
    public Page<ListingResponse> getPendingListings(Pageable pageable) {
        return listingRepository.findByStatus(ListingStatus.PENDING, pageable)
                .map(listingMapper::toResponse);
    }
    @Override
    public ListingResponse approveListing(Long id) {
        Listing listing = listingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException ("Listing not found"));

        if (listing.getStatus() != ListingStatus.PENDING) {
            throw new ResourceNotFoundException ("Only PENDING listings can be approved");
        }

        listing.setStatus(ListingStatus.APPROVED);
        listing.setReviewedAt(LocalDateTime.now());

        return listingMapper.toResponse(listingRepository.save(listing));
    }

    @Override
    public ListingResponse rejectListing(Long id) {
        Listing listing = listingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException ("Listing not found"));

        if (listing.getStatus() != ListingStatus.PENDING) {
            throw new ResourceNotFoundException ("Only PENDING listings can be rejected");
        }

        listing.setStatus(ListingStatus.REJECTED);
        listing.setReviewedAt(LocalDateTime.now());

        return listingMapper.toResponse(listingRepository.save(listing));
    }

    @Override
    public ListingResponse markAsRented(Long id) {
        Listing listing = listingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException ("Listing not found"));

        if (listing.getStatus() != ListingStatus.APPROVED) {
            throw new ResourceNotFoundException ("Only APPROVED listings can be marked as rented");
        }

        listing.setStatus(ListingStatus.RENTED);

        return listingMapper.toResponse(listingRepository.save(listing));
    }

    // TENANT + PUBLIC
    @Override
    public Page<ListingResponse> searchListings(ListingFilter filter, Pageable pageable) {
        return listingRepository.searchListings(
                filter.minPrice(),
                filter.maxPrice(),
                filter.type(),
                filter.keyword(),
                filter.city(),
                pageable
        ).map(listingMapper::toResponse);
    }

    @Override
    public ListingResponse getListingById(Long id) {
        Listing listing = listingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException ("Listing not found"));

        if (listing.getStatus() != ListingStatus.APPROVED) {
            throw new ResourceNotFoundException ("Listing not available");
        }

        return listingMapper.toResponse(listing);
    }
}