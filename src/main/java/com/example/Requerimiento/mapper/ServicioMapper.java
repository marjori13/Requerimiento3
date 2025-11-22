package com.example.Requerimiento.mapper;


import com.example.Requerimiento.dto.ServicioDTO;
import com.example.Requerimiento.entity.Servicio;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;


@Mapper(componentModel = "spring")
public interface ServicioMapper {

    @Mapping(source = "estado.id", target = "estadoId")
    ServicioDTO toDTO(Servicio servicio);

    @InheritInverseConfiguration
    @Mapping(target = "estado", ignore = true)
    @Mapping(target = "servicioVehiculos", ignore = true)
    Servicio toEntity(ServicioDTO dto);

    List<ServicioDTO> toDTOs(List<Servicio> list);
}

