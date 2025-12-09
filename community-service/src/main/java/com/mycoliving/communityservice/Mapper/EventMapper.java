package com.mycoliving.communityservice.Mapper;

import com.mycoliving.communityservice.Domain.DTO.event.EventCreateUpdateDto;
import com.mycoliving.communityservice.Domain.DTO.event.EventReadDto;
import com.mycoliving.communityservice.Domain.Entity.Event;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface EventMapper {
    EventReadDto toReadDto(Event event);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    Event toEntity(EventCreateUpdateDto dto);
}
