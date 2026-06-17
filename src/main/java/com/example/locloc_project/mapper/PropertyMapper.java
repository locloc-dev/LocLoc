package com.example.locloc_project.mapper;

import com.example.locloc_project.dto.PropertyResponse;
import com.example.locloc_project.entity.Property;
import com.example.locloc_project.entity.PropertyImage;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.Collections;
import java.util.List;

@Mapper(componentModel = "spring")
public interface PropertyMapper {

    @Mapping(source = "owner.id", target = "ownerId")
    @Mapping(target = "images", expression = "java(mapImages(property))")
    PropertyResponse toResponse(Property property);

    default List<String> mapImages(Property property) {

        if (property.getImages() == null) {
            return Collections.emptyList();
        }

        return property.getImages()
                .stream()
                .map(PropertyImage::getImageUrl)
                .toList();
    }
}
