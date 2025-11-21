package com.example.Requerimiento.mapper;

import com.example.Requerimiento.dto.TipodocumentoDTO;
import com.example.Requerimiento.entity.Tipodocumento;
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
public class TipodocumentoMapperImpl implements TipodocumentoMapper {

    @Override
    public Tipodocumento toEntity(TipodocumentoDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Tipodocumento.TipodocumentoBuilder tipodocumento = Tipodocumento.builder();

        tipodocumento.id( dto.getId() );
        tipodocumento.tipo( dto.getTipo() );

        return tipodocumento.build();
    }

    @Override
    public TipodocumentoDTO toDTO(Tipodocumento entity) {
        if ( entity == null ) {
            return null;
        }

        TipodocumentoDTO.TipodocumentoDTOBuilder tipodocumentoDTO = TipodocumentoDTO.builder();

        tipodocumentoDTO.id( entity.getId() );
        tipodocumentoDTO.tipo( entity.getTipo() );

        return tipodocumentoDTO.build();
    }

    @Override
    public List<TipodocumentoDTO> toDTOList(List<Tipodocumento> entities) {
        if ( entities == null ) {
            return null;
        }

        List<TipodocumentoDTO> list = new ArrayList<TipodocumentoDTO>( entities.size() );
        for ( Tipodocumento tipodocumento : entities ) {
            list.add( toDTO( tipodocumento ) );
        }

        return list;
    }
}
