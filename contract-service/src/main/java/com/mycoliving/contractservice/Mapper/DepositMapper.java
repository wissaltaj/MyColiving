package com.mycoliving.contractservice.Mapper;

import com.mycoliving.contractservice.Domain.DTO.deposit.DepositCreateUpdateDto;
import com.mycoliving.contractservice.Domain.DTO.deposit.DepositReadDto;
import com.mycoliving.contractservice.Domain.Entity.Deposit;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface DepositMapper {

    @Mapping(target = "contractId", source = "contract.id")
    DepositReadDto toReadDto(Deposit deposit);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "contract", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Deposit toEntity(DepositCreateUpdateDto dto);
}
