package com.example.locloc_project.service;


import com.example.locloc_project.dto.PropertyRequest;
import com.example.locloc_project.dto.PropertyResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface PropertyService {
    // OWNER
    PropertyResponse createProperty(PropertyRequest request, Long ownerId);

    PropertyResponse updateProperty(Long id, PropertyRequest request, Long ownerId);

    void deleteProperty(Long id, Long ownerId);

    List<PropertyResponse> getMyProperties(Long ownerId);

    // ADMIN
    Page<PropertyResponse> getAllProperties(Pageable pageable);

    List<PropertyResponse> getPendingProperties();

    PropertyResponse approveProperty(Long id);

    PropertyResponse rejectProperty(Long id);

    // PUBLIC
    PropertyResponse getPropertyById(Long id);

    List<PropertyResponse> getApprovedProperties();
}
