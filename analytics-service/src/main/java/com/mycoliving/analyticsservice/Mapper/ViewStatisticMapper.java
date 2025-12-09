package com.mycoliving.analyticsservice.Mapper;

import com.mycoliving.analyticsservice.Domain.DTO.viewstatistic.ViewStatisticCreateUpdateDto;
import com.mycoliving.analyticsservice.Domain.DTO.viewstatistic.ViewStatisticReadDto;
import com.mycoliving.analyticsservice.Domain.Entity.ViewStatistic;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface ViewStatisticMapper {
    ViewStatisticReadDto toReadDto(ViewStatistic viewStatistic);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    ViewStatistic toEntity(ViewStatisticCreateUpdateDto dto);
}
