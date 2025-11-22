package com.example.Requerimiento.mapper;

import com.example.Requerimiento.dto.TiendaDTO;
import com.example.Requerimiento.entity.Tienda;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;


@Mapper(componentModel = "spring")
public interface TiendaMapper {


    @Mapping(source = "estado.id", target = "estadoId")
    TiendaDTO toDTO(Tienda tienda);

    @InheritInverseConfiguration


    @Mapping(target = "estado.id", source = "estadoId")
    @Mapping(target = "detalles", ignore = true)
    Tienda toEntity(TiendaDTO dto);

    List<TiendaDTO> toDTOs(List<Tienda> list);
}

