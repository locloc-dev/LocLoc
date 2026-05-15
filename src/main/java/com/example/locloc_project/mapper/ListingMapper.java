package com.example.locloc_project.mapper;

import com.example.locloc_project.entity.Listing;
import com.example.locloc_project.entity.dto.ListingRequest;
import com.example.locloc_project.entity.dto.ListingResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ListingMapper {

    Listing toEntity(ListingRequest dto);

    @Mapping(source = "property.id", target = "propertyId")
    ListingResponse toResponse(Listing listing);
}