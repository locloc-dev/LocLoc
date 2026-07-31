package com.example.locloc_project.mapper;

import com.example.locloc_project.dto.ConversationResponse;
import com.example.locloc_project.dto.ParticipantSummary;
import com.example.locloc_project.entity.Conversation;
import com.example.locloc_project.entity.Message;
import com.example.locloc_project.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = {MessageMapper.class})
public interface ConversationMapper {

    @Mapping(source = "conversation.id", target = "id")
    @Mapping(source = "conversation.listing.id", target = "listingId")
    @Mapping(source = "conversation.listing.title", target = "listingTitle")
    @Mapping(source = "conversation.active", target = "isActive") // vérifie le nom exact du getter
    @Mapping(source = "conversation.participants", target = "participants")
    @Mapping(source = "lastMessage", target = "lastMessage")
    ConversationResponse toResponse(Conversation conversation, Message lastMessage);

    @Mapping(target = "fullName", expression = "java(user.getFirstName() + \" \" + user.getLastName())")
    ParticipantSummary toParticipantSummary(User user);

    List<ParticipantSummary> toParticipantSummaries(List<User> users);}
