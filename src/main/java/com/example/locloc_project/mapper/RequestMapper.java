package com.example.locloc_project.mapper;

import com.example.locloc_project.entity.Request;
import com.example.locloc_project.dto.RequestCreateDTO;
import com.example.locloc_project.dto.RequestResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RequestMapper {

    Request toEntity(RequestCreateDTO dto);

    RequestResponse toResponse(Request request);
}