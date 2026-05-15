package com.example.locloc_project.service.Impl;

import com.example.locloc_project.entity.Property;
import com.example.locloc_project.entity.User;
import com.example.locloc_project.entity.dto.PropertyRequest;
import com.example.locloc_project.entity.dto.PropertyResponse;
import com.example.locloc_project.mapper.PropertyMapper;
import com.example.locloc_project.repository.PropertyRepository;
import com.example.locloc_project.repository.UserRepository;
import com.example.locloc_project.service.PropertyService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class PropertyServiceImpl implements PropertyService {

    private final PropertyRepository propertyRepository;
    private final UserRepository userRepository;
    private final PropertyMapper propertyMapper;

    // OWNER
    @Override
    public PropertyResponse createProperty(PropertyRequest request, Long ownerId) {
        log.info("Creating property for ownerId: {}", ownerId);

        User owner = userRepository.findById(ownerId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Property property = Property.builder()
                .description(request.getDescription())
                .address(request.getAddress())
                .city(request.getCity())
                .owner(owner)
                .build();

        return propertyMapper.toResponse(propertyRepository.save(property));
    }

    @Override
    public PropertyResponse updateProperty(Long id, PropertyRequest request, Long ownerId) {
        Property property = propertyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Property not found"));

        if (!property.getOwner().getId().equals(ownerId)) {
            throw new RuntimeException("You don't own this property");
        }

        property.setDescription(request.getDescription());
        property.setAddress(request.getAddress());
        property.setCity(request.getCity());

        return propertyMapper.toResponse(propertyRepository.save(property));
    }

    @Override
    public void deleteProperty(Long id, Long ownerId) {
        Property property = propertyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Property not found"));

        if (!property.getOwner().getId().equals(ownerId)) {
            throw new RuntimeException("You don't own this property");
        }

        propertyRepository.delete(property);
    }

    @Override
    public List<PropertyResponse> getMyProperties(Long ownerId) {
        return propertyRepository.findByOwnerId(ownerId)
                .stream()
                .map(propertyMapper::toResponse)
                .toList();
    }

    // ADMIN
    @Override
    public Page<PropertyResponse> getAllProperties(Pageable pageable) {
        return propertyRepository.findAll(pageable)
                .map(propertyMapper::toResponse);
    }

    // PUBLIC
    @Override
    public PropertyResponse getPropertyById(Long id) {
        Property property = propertyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Property not found"));

        return propertyMapper.toResponse(property);
    }
}