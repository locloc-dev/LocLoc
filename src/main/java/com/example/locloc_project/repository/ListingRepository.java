package com.example.locloc_project.repository;

import com.example.locloc_project.entity.Listing;
import com.example.locloc_project.enums.ListingStatus;
import com.example.locloc_project.enums.ListingType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ListingRepository extends JpaRepository<Listing, Long> {

    Page<Listing> findByStatus(ListingStatus status, Pageable pageable);
    List<Listing> findByPropertyId(Long propertyId);
    List<Listing> findByPropertyOwnerId(Long ownerId);

    @Query("""
        SELECT l FROM Listing l
        WHERE (:minPrice IS NULL OR l.price >= :minPrice)
        AND (:maxPrice IS NULL OR l.price <= :maxPrice)
        AND (:type IS NULL OR l.type = :type)
        AND (:keyword IS NULL OR LOWER(l.title) LIKE LOWER(CONCAT('%', :keyword, '%')))
        AND (:city IS NULL OR l.property.city = :city)
        AND l.status = 'APPROVED'
    """)
    Page<Listing> searchListings(
        @Param("minPrice") Double minPrice,
        @Param("maxPrice") Double maxPrice,
        @Param("type") ListingType type,
        @Param("keyword") String keyword,
        @Param("city") String city,
        Pageable pageable
    );
}