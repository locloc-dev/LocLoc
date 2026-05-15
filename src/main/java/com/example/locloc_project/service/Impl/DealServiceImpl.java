package com.example.locloc_project.service.Impl;

import com.example.locloc_project.entity.Deal;
import com.example.locloc_project.entity.Request;
import com.example.locloc_project.entity.User;
import com.example.locloc_project.enums.DealStatus;
import com.example.locloc_project.enums.RequestStatus;
import com.example.locloc_project.exception.ResourceNotFoundException;
import com.example.locloc_project.repository.DealRepository;
import com.example.locloc_project.repository.RequestRepository;
import com.example.locloc_project.service.DealService;
import com.example.locloc_project.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class DealServiceImpl implements DealService {

    private final DealRepository dealRepository;
    private final RequestRepository requestRepository;
    private final UserService userService;

    @Override
    public Deal createDeal(Long requestId) {
        log.info("Creating deal for requestId: {}", requestId);

        User currentUser = userService.getCurrentUser();

        Request request = requestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        // request doit être ACCEPTED
        if (request.getStatus() != RequestStatus.ACCEPTED) {
            log.error("Cannot create deal, request is not accepted");
            throw new RuntimeException("Request must be accepted");
        }

//        if (!request.getListing().getOwner().getId().equals(currentUser.getId())) {
//            log.error("Unauthorized deal creation attempt by user {}", currentUser.getId());
//            throw new RuntimeException("You are not the owner of this listing");
//        }

        if (dealRepository.findByRequestId(requestId).isPresent()) {
            log.error("Deal already exists for this request");
            throw new RuntimeException("Deal already exists");
        }

        Deal deal = Deal.builder()
                .request(request)
                .listing(request.getListing())
                .status(DealStatus.CREATED)
                .build();

        Deal saved = dealRepository.save(deal);

        log.info("Deal created with id: {}", saved.getId());

        return saved;
    }

    @Override
    public Deal getDealByRequest(Long requestId) {
        log.debug("Fetching deal for requestId: {}", requestId);

        return dealRepository.findByRequestId(requestId)
                .orElseThrow(() -> new ResourceNotFoundException("Deal not found"));
    }
}