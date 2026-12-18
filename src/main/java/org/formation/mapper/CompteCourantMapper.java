package org.formation.mapper;

import org.formation.dto.CompteCourantDto;
import org.formation.entity.CompteCourant;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface CompteCourantMapper {

    CompteCourantDto toDto(CompteCourant compte);

}
