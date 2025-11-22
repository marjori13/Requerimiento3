package com.example.Requerimiento.mapper;


import com.example.Requerimiento.dto.ServiciovehiculoDTO;
import com.example.Requerimiento.entity.Serviciovehiculo;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;


@Mapper(componentModel = "spring")
public interface ServiciovehiculoMapper {
    @Mapping(source = "servicio.id", target = "servicioId")
    @Mapping(source = "vehiculo.id", target = "vehiculoId")
    @Mapping(source = "chofer.id", target = "choferId")
    @Mapping(source = "almacen.id", target = "almacenId")
    @Mapping(source = "estado.id", target = "estadoId")
    ServiciovehiculoDTO toDTO(Serviciovehiculo serviciovehiculo);

    @InheritInverseConfiguration
    @Mapping(target = "servicio.id", source = "servicioId")
    @Mapping(target = "vehiculo.id", source = "vehiculoId")
    @Mapping(target = "chofer.id", source = "choferId")
    @Mapping(target = "almacen.id", source = "almacenId")
    @Mapping(target = "estado.id", source = "estadoId")
    @Mapping(target = "detalles", ignore = true)
    Serviciovehiculo toEntity(ServiciovehiculoDTO dto);

    List<ServiciovehiculoDTO> toDTOs(List<Serviciovehiculo> list);
}

