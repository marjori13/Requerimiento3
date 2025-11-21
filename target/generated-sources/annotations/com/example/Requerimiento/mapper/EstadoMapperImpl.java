package com.example.Requerimiento.mapper;

import com.example.Requerimiento.dto.EstadoDTO;
import com.example.Requerimiento.entity.Estado;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-21T01:51:15-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8 (Microsoft)"
)
@Component
public class EstadoMapperImpl implements EstadoMapper {

    @Override
    public Estado toEntity(EstadoDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Estado.EstadoBuilder estado = Estado.builder();

        estado.id( dto.getId() );
        estado.estado( dto.getEstado() );

        return estado.build();
    }

    @Override
    public EstadoDTO toDTO(Estado entity) {
        if ( entity == null ) {
            return null;
        }

        EstadoDTO.EstadoDTOBuilder estadoDTO = EstadoDTO.builder();

        estadoDTO.id( entity.getId() );
        estadoDTO.estado( entity.getEstado() );

        return estadoDTO.build();
    }

    @Override
    public List<EstadoDTO> toDTOList(List<Estado> entities) {
        if ( entities == null ) {
            return null;
        }

        List<EstadoDTO> list = new ArrayList<EstadoDTO>( entities.size() );
        for ( Estado estado : entities ) {
            list.add( toDTO( estado ) );
        }

        return list;
    }
}
