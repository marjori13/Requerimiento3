package com.example.Requerimiento.mapper;


import com.example.Requerimiento.dto.DocumentodetalleDTO;
import com.example.Requerimiento.entity.Documentodetalle;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;


@Mapper(componentModel = "spring")
public interface DocumentodetalleMapper {

    @Mapping(source = "tipoDocumento.id", target = "tipoDocumentoId")
    @Mapping(source = "detalle.id", target = "detalleId")
    @Mapping(source = "estado.id", target = "estadoId")
    DocumentodetalleDTO toDTO(Documentodetalle documentoDetalle);

    @InheritInverseConfiguration
    @Mapping(target = "tipoDocumento.id", source = "tipoDocumentoId")
    @Mapping(target = "detalle.id", source = "detalleId")
    @Mapping(target = "estado.id", source = "estadoId")
    Documentodetalle toEntity(DocumentodetalleDTO dto);

    List<DocumentodetalleDTO> toDTOs(List<Documentodetalle> list);
}

