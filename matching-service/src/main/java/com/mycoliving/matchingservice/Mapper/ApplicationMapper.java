package com.mycoliving.matchingservice.Mapper;

import com.mycoliving.matchingservice.Domain.DTO.application.ApplicationCreateUpdateDto;
import com.mycoliving.matchingservice.Domain.DTO.application.ApplicationReadDto;
import com.mycoliving.matchingservice.Domain.Entity.Application;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface ApplicationMapper {

    ApplicationReadDto toReadDto(Application application);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Application toEntity(ApplicationCreateUpdateDto dto);
}
