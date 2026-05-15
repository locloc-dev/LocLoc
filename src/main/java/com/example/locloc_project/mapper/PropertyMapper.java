package com.example.locloc_project.mapper;

import com.example.locloc_project.entity.Property;
import com.example.locloc_project.entity.dto.PropertyResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PropertyMapper {
    @Mapping(source = "owner.id", target = "ownerId")
    PropertyResponse toResponse(Property property);
}
