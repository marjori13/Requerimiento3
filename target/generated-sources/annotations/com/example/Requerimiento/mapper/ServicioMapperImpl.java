package com.example.Requerimiento.mapper;

import com.example.Requerimiento.dto.ServicioDTO;
import com.example.Requerimiento.entity.Estado;
import com.example.Requerimiento.entity.Servicio;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-21T02:11:09-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8 (Microsoft)"
)
@Component
public class ServicioMapperImpl implements ServicioMapper {

    @Override
    public ServicioDTO toDTO(Servicio servicio) {
        if ( servicio == null ) {
            return null;
        }

        ServicioDTO.ServicioDTOBuilder servicioDTO = ServicioDTO.builder();

        servicioDTO.estadoId( servicioEstadoId( servicio ) );
        servicioDTO.id( servicio.getId() );
        servicioDTO.codigo( servicio.getCodigo() );
        servicioDTO.fecha( servicio.getFecha() );

        return servicioDTO.build();
    }

    @Override
    public Servicio toEntity(ServicioDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Servicio.ServicioBuilder servicio = Servicio.builder();

        servicio.id( dto.getId() );
        servicio.codigo( dto.getCodigo() );
        if ( dto.getFecha() != null ) {
            servicio.fecha( new Date( dto.getFecha().getTime() ) );
        }

        return servicio.build();
    }

    @Override
    public List<ServicioDTO> toDTOs(List<Servicio> list) {
        if ( list == null ) {
            return null;
        }

        List<ServicioDTO> list1 = new ArrayList<ServicioDTO>( list.size() );
        for ( Servicio servicio : list ) {
            list1.add( toDTO( servicio ) );
        }

        return list1;
    }

    private Long servicioEstadoId(Servicio servicio) {
        if ( servicio == null ) {
            return null;
        }
        Estado estado = servicio.getEstado();
        if ( estado == null ) {
            return null;
        }
        Long id = estado.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }
}
