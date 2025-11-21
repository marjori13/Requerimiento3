package com.example.Requerimiento.mapper;

import com.example.Requerimiento.dto.TiendaDTO;
import com.example.Requerimiento.entity.Estado;
import com.example.Requerimiento.entity.Tienda;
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
public class TiendaMapperImpl implements TiendaMapper {

    @Override
    public TiendaDTO toDTO(Tienda tienda) {
        if ( tienda == null ) {
            return null;
        }

        TiendaDTO.TiendaDTOBuilder tiendaDTO = TiendaDTO.builder();

        tiendaDTO.estadoId( tiendaEstadoId( tienda ) );
        tiendaDTO.id( tienda.getId() );
        tiendaDTO.ruc( tienda.getRuc() );
        tiendaDTO.razonSocial( tienda.getRazonSocial() );
        tiendaDTO.telefono( tienda.getTelefono() );
        tiendaDTO.vhInicio( tienda.getVhInicio() );
        tiendaDTO.vhFin( tienda.getVhFin() );
        tiendaDTO.direccion( tienda.getDireccion() );

        return tiendaDTO.build();
    }

    @Override
    public Tienda toEntity(TiendaDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Tienda.TiendaBuilder tienda = Tienda.builder();

        tienda.estado( tiendaDTOToEstado( dto ) );
        tienda.id( dto.getId() );
        tienda.ruc( dto.getRuc() );
        tienda.razonSocial( dto.getRazonSocial() );
        tienda.telefono( dto.getTelefono() );
        tienda.vhInicio( dto.getVhInicio() );
        tienda.vhFin( dto.getVhFin() );
        tienda.direccion( dto.getDireccion() );

        return tienda.build();
    }

    @Override
    public List<TiendaDTO> toDTOs(List<Tienda> list) {
        if ( list == null ) {
            return null;
        }

        List<TiendaDTO> list1 = new ArrayList<TiendaDTO>( list.size() );
        for ( Tienda tienda : list ) {
            list1.add( toDTO( tienda ) );
        }

        return list1;
    }

    private Long tiendaEstadoId(Tienda tienda) {
        if ( tienda == null ) {
            return null;
        }
        Estado estado = tienda.getEstado();
        if ( estado == null ) {
            return null;
        }
        Long id = estado.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    protected Estado tiendaDTOToEstado(TiendaDTO tiendaDTO) {
        if ( tiendaDTO == null ) {
            return null;
        }

        Estado.EstadoBuilder estado = Estado.builder();

        estado.id( tiendaDTO.getEstadoId() );

        return estado.build();
    }
}
