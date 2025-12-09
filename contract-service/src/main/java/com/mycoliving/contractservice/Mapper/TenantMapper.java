package com.mycoliving.contractservice.Mapper;

import com.mycoliving.contractservice.Domain.DTO.tenant.TenantCreateUpdateDto;
import com.mycoliving.contractservice.Domain.DTO.tenant.TenantReadDto;
import com.mycoliving.contractservice.Domain.Entity.Tenant;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface TenantMapper {

    TenantReadDto toReadDto(Tenant tenant);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Tenant toEntity(TenantCreateUpdateDto dto);
}
