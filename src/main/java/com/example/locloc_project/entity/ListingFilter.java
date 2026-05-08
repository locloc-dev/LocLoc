package com.example.locloc_project.entity;

public record ListingFilter(
        Double minPrice,
        Double maxPrice,
        String type,
        String keyword,
        String city
) {}