package com.mycoliving.contractservice.Mapper;

import com.mycoliving.contractservice.Domain.DTO.rent.RentCreateUpdateDto;
import com.mycoliving.contractservice.Domain.DTO.rent.RentReadDto;
import com.mycoliving.contractservice.Domain.Entity.Rent;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface RentMapper {

    @Mapping(target = "contractId", source = "contract.id")
    RentReadDto toReadDto(Rent rent);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "contract", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    Rent toEntity(RentCreateUpdateDto dto);
}
