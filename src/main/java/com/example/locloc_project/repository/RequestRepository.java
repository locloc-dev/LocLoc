package com.example.locloc_project.repository;

import com.example.locloc_project.entity.Request;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RequestRepository extends JpaRepository<Request, Long> {

    Page<Request> findByListingId(Long listingId, Pageable pageable);

    Page<Request> findByUserId(Long userId, Pageable pageable);
}