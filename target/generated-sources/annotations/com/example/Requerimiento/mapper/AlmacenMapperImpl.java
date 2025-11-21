package com.example.Requerimiento.mapper;

import com.example.Requerimiento.dto.AlmacenDTO;
import com.example.Requerimiento.entity.Almacen;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-21T01:51:16-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8 (Microsoft)"
)
@Component
public class AlmacenMapperImpl implements AlmacenMapper {

    @Override
    public Almacen toEntity(AlmacenDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Almacen.AlmacenBuilder almacen = Almacen.builder();

        almacen.id( dto.getId() );
        almacen.nombre( dto.getNombre() );

        return almacen.build();
    }

    @Override
    public AlmacenDTO toDTO(Almacen entity) {
        if ( entity == null ) {
            return null;
        }

        AlmacenDTO.AlmacenDTOBuilder almacenDTO = AlmacenDTO.builder();

        almacenDTO.id( entity.getId() );
        almacenDTO.nombre( entity.getNombre() );

        return almacenDTO.build();
    }

    @Override
    public List<AlmacenDTO> toDTOList(List<Almacen> entities) {
        if ( entities == null ) {
            return null;
        }

        List<AlmacenDTO> list = new ArrayList<AlmacenDTO>( entities.size() );
        for ( Almacen almacen : entities ) {
            list.add( toDTO( almacen ) );
        }

        return list;
    }
}
