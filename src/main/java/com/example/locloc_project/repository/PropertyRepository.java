package com.example.locloc_project.repository;

import com.example.locloc_project.entity.Property;
import com.example.locloc_project.enums.PropertyStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PropertyRepository extends JpaRepository<Property, Long> {
    List<Property> findByOwnerId(Long ownerId);

    List<Property> findByStatus(PropertyStatus status);
}
