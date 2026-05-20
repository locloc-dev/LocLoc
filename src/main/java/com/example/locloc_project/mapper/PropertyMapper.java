package com.example.locloc_project.mapper;

import com.example.locloc_project.dto.PropertyResponse;
import com.example.locloc_project.entity.Property;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PropertyMapper {
    @Mapping(source = "owner.id", target = "ownerId")
    PropertyResponse toResponse(Property property);
}
