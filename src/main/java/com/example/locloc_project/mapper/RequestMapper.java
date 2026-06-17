package com.example.locloc_project.mapper;

import com.example.locloc_project.entity.Request;
import com.example.locloc_project.dto.RequestCreateDTO;
import com.example.locloc_project.dto.RequestResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RequestMapper {

    Request toEntity(RequestCreateDTO dto);

    @Mapping(
            target = "tenantName",
            expression = "java(request.getUser().getFirstName() + \" \" + request.getUser().getLastName())"
    )
    @Mapping(target = "tenantEmail", source = "user.email")
    RequestResponse toResponse(Request request);
}