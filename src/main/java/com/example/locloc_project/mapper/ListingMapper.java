package com.example.locloc_project.mapper;

import com.example.locloc_project.entity.Listing;
import com.example.locloc_project.entity.dto.ListingRequest;
import com.example.locloc_project.entity.dto.ListingResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ListingMapper {

    Listing toEntity(ListingRequest dto);

    ListingResponse toResponse(Listing listing);
}