package com.mycoliving.contractservice.Mapper;

import com.mycoliving.contractservice.Domain.DTO.contract.ContractCreateUpdateDto;
import com.mycoliving.contractservice.Domain.DTO.contract.ContractReadDto;
import com.mycoliving.contractservice.Domain.Entity.Contract;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface ContractMapper {

    @Mapping(target = "tenantId", source = "tenant.id")
    ContractReadDto toReadDto(Contract contract);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "tenant", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Contract toEntity(ContractCreateUpdateDto dto);
}
