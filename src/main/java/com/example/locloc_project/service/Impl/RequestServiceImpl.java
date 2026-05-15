package com.example.locloc_project.service.Impl;

import com.example.locloc_project.entity.Listing;
import com.example.locloc_project.entity.Request;
import com.example.locloc_project.entity.User;
import com.example.locloc_project.enums.RequestStatus;
import com.example.locloc_project.enums.RequestType;
import com.example.locloc_project.repository.ListingRepository;
import com.example.locloc_project.repository.RequestRepository;
import com.example.locloc_project.repository.UserRepository;
import com.example.locloc_project.service.RequestService;
import com.example.locloc_project.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class RequestServiceImpl implements RequestService {

    private final RequestRepository requestRepository;
    private final UserRepository userRepository;
    private final ListingRepository listingRepository;
    private final UserService userService;

    @Override
    public Request createRequest(Long listingId, RequestType type, String message) {

        User currentUser = userService.getCurrentUser();

        Listing listing = listingRepository.findById(listingId)
                .orElseThrow(() -> new RuntimeException("Listing not found"));

        Request request = Request.builder()
                .user(currentUser)
                .listing(listing)
                .type(type)
                .message(message)
                .status(RequestStatus.PENDING)
                .build();

        return requestRepository.save(request);
    }

    @Override
    public Page<Request> getRequestsByUser(Long userId, Pageable pageable) {
        log.debug("Fetching requests for userId: {}", userId);
        return requestRepository.findByUserId(userId, pageable);
    }

    @Override
    public Page<Request> getRequestsByListing(Long listingId, Pageable pageable) {
        log.debug("Fetching requests for listingId: {}", listingId);
        return requestRepository.findByListingId(listingId, pageable);
    }

    @Override
    public Request acceptRequest(Long requestId) {
        log.info("Accepting request id: {}", requestId);

        User currentUser = userService.getCurrentUser();


        Request request = requestRepository.findById(requestId).orElseThrow(() -> new RuntimeException("Request not found"));

//        if (!request.getListing().getOwner().getId().equals(currentUser.getId())) {
//            log.error("Unauthorized attempt to accept request {}", requestId);
//            throw new RuntimeException("You are not the owner of this listing");
//        }

        request.setStatus(RequestStatus.ACCEPTED);

        return requestRepository.save(request);
    }

    @Override
    public Request rejectRequest(Long requestId) {

        User currentUser = userService.getCurrentUser();

        Request request = requestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));

//        if (!request.getListing().getOwner().getId().equals(currentUser.getId())) {
//            throw new RuntimeException("Not allowed");
//        }

        request.setStatus(RequestStatus.REJECTED);

        return requestRepository.save(request);
    }
}