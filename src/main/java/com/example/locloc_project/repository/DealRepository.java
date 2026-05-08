package com.example.locloc_project.repository;

import com.example.locloc_project.entity.Deal;
import com.example.locloc_project.enums.DealStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DealRepository extends JpaRepository<Deal, Long> {

    Optional<Deal> findByRequestId(Long requestId);

    boolean existsByListingIdAndStatus(Long listingId, DealStatus status);
}