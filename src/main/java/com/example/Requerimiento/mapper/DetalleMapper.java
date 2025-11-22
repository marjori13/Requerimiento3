package com.example.Requerimiento.mapper;

import com.example.Requerimiento.dto.DetalleDTO;
import com.example.Requerimiento.entity.Detalle;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;


@Mapper(componentModel = "spring")
public interface DetalleMapper {
    @Mapping(source = "tienda.id", target = "tiendaId")
    @Mapping(source = "servicioVehiculo.id", target = "servicioVehiculoId")
    @Mapping(source = "estado.id", target = "estadoId")
    DetalleDTO toDTO(Detalle detalle);

    @InheritInverseConfiguration
    @Mapping(target = "tienda.id", source = "tiendaId")
    @Mapping(target = "servicioVehiculo.id", source = "servicioVehiculoId")
    @Mapping(target = "estado.id", source = "estadoId")
    @Mapping(target = "documentoDetalles", ignore = true)
    Detalle toEntity(DetalleDTO detalleDTO);

    List<DetalleDTO> toDTOs(List<Detalle> list);
}

