package com.example.locloc_project.service;

import com.example.locloc_project.entity.Request;
import com.example.locloc_project.enums.RequestType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface RequestService {

    Request createRequest(Long listingId, RequestType type, String message);

    Page<Request> getRequestsByUser(Long userId, Pageable pageable);

    Page<Request> getRequestsByListing(Long listingId, Pageable pageable);

    Request acceptRequest(Long requestId);

    Request rejectRequest(Long requestId);
}