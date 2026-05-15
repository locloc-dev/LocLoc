package com.example.locloc_project.filter;

import com.example.locloc_project.enums.ListingType;

public record ListingFilter(
        Double minPrice,
        Double maxPrice,
        ListingType type,
        String keyword,
        String city
) {}