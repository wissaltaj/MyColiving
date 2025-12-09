package com.mycoliving.matchingservice.Mapper;

import com.mycoliving.matchingservice.Domain.DTO.matchingscore.MatchingScoreCreateUpdateDto;
import com.mycoliving.matchingservice.Domain.DTO.matchingscore.MatchingScoreReadDto;
import com.mycoliving.matchingservice.Domain.Entity.MatchingScore;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface MatchingScoreMapper {

    MatchingScoreReadDto toReadDto(MatchingScore matchingScore);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    MatchingScore toEntity(MatchingScoreCreateUpdateDto dto);
}
