package com.example.locloc_project.mapper;

import com.example.locloc_project.entity.Deal;
import com.example.locloc_project.entity.dto.DealResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DealMapper {

    DealResponse toResponse(Deal deal);
}