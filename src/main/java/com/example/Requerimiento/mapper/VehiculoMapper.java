package com.example.Requerimiento.mapper;

import com.example.Requerimiento.dto.VehiculoDTO;
import com.example.Requerimiento.entity.Vehiculo;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;


@Mapper(componentModel = "spring")
public interface VehiculoMapper {
    @Mapping(source = "estado.id", target = "estadoId")
    VehiculoDTO toDTO(Vehiculo vehiculo);

    @InheritInverseConfiguration
    @Mapping(target = "estado.id", source = "estadoId")
    @Mapping(target = "servicioVehiculos", ignore = true)
    Vehiculo toEntity(VehiculoDTO dto);

    List<VehiculoDTO> toDTOs(List<Vehiculo> list);
}

