package com.mycoliving.analyticsservice.Mapper;

import com.mycoliving.analyticsservice.Domain.DTO.activitylog.ActivityLogCreateUpdateDto;
import com.mycoliving.analyticsservice.Domain.DTO.activitylog.ActivityLogReadDto;
import com.mycoliving.analyticsservice.Domain.Entity.ActivityLog;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface ActivityLogMapper {
    ActivityLogReadDto toReadDto(ActivityLog activityLog);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    ActivityLog toEntity(ActivityLogCreateUpdateDto dto);
}
