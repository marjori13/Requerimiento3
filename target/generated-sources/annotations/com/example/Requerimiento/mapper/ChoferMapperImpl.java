package com.example.Requerimiento.mapper;

import com.example.Requerimiento.dto.ChoferDTO;
import com.example.Requerimiento.entity.Chofer;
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
public class ChoferMapperImpl implements ChoferMapper {

    @Override
    public Chofer toEntity(ChoferDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Chofer.ChoferBuilder chofer = Chofer.builder();

        chofer.id( dto.getId() );
        chofer.nombres( dto.getNombres() );
        chofer.apellidos( dto.getApellidos() );
        chofer.numLicencia( dto.getNumLicencia() );
        chofer.dni( dto.getDni() );

        return chofer.build();
    }

    @Override
    public ChoferDTO toDTO(Chofer entity) {
        if ( entity == null ) {
            return null;
        }

        ChoferDTO.ChoferDTOBuilder choferDTO = ChoferDTO.builder();

        choferDTO.id( entity.getId() );
        choferDTO.nombres( entity.getNombres() );
        choferDTO.apellidos( entity.getApellidos() );
        choferDTO.numLicencia( entity.getNumLicencia() );
        choferDTO.dni( entity.getDni() );

        return choferDTO.build();
    }

    @Override
    public List<ChoferDTO> toDTOList(List<Chofer> entities) {
        if ( entities == null ) {
            return null;
        }

        List<ChoferDTO> list = new ArrayList<ChoferDTO>( entities.size() );
        for ( Chofer chofer : entities ) {
            list.add( toDTO( chofer ) );
        }

        return list;
    }
}
