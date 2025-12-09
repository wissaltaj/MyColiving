package com.mycoliving.communityservice.Mapper;

import com.mycoliving.communityservice.Domain.DTO.message.MessageCreateUpdateDto;
import com.mycoliving.communityservice.Domain.DTO.message.MessageReadDto;
import com.mycoliving.communityservice.Domain.Entity.Message;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface MessageMapper {
    MessageReadDto toReadDto(Message message);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Message toEntity(MessageCreateUpdateDto dto);
}
