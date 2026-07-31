package com.example.locloc_project.mapper;

import com.example.locloc_project.dto.MessageResponse;
import com.example.locloc_project.entity.Message;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface MessageMapper {

    @Mapping(source = "sender.id", target = "senderId")
    @Mapping(target = "senderName", expression = "java(message.getSender().getFirstName() + \" \" + message.getSender().getLastName())")
    @Mapping(source = "conversation.id", target = "conversationId")
    MessageResponse toResponse(Message message);
}