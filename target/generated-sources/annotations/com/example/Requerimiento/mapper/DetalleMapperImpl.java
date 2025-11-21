package com.example.Requerimiento.mapper;

import com.example.Requerimiento.dto.DetalleDTO;
import com.example.Requerimiento.entity.Detalle;
import com.example.Requerimiento.entity.Estado;
import com.example.Requerimiento.entity.Serviciovehiculo;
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
public class DetalleMapperImpl implements DetalleMapper {

    @Override
    public DetalleDTO toDTO(Detalle detalle) {
        if ( detalle == null ) {
            return null;
        }

        DetalleDTO.DetalleDTOBuilder detalleDTO = DetalleDTO.builder();

        detalleDTO.tiendaId( detalleTiendaId( detalle ) );
        detalleDTO.servicioVehiculoId( detalleServicioVehiculoId( detalle ) );
        detalleDTO.estadoId( detalleEstadoId( detalle ) );
        detalleDTO.id( detalle.getId() );
        detalleDTO.volumen( detalle.getVolumen() );

        return detalleDTO.build();
    }

    @Override
    public Detalle toEntity(DetalleDTO detalleDTO) {
        if ( detalleDTO == null ) {
            return null;
        }

        Detalle.DetalleBuilder detalle = Detalle.builder();

        detalle.tienda( detalleDTOToTienda( detalleDTO ) );
        detalle.servicioVehiculo( detalleDTOToServiciovehiculo( detalleDTO ) );
        detalle.estado( detalleDTOToEstado( detalleDTO ) );
        detalle.id( detalleDTO.getId() );
        detalle.volumen( detalleDTO.getVolumen() );

        return detalle.build();
    }

    @Override
    public List<DetalleDTO> toDTOs(List<Detalle> list) {
        if ( list == null ) {
            return null;
        }

        List<DetalleDTO> list1 = new ArrayList<DetalleDTO>( list.size() );
        for ( Detalle detalle : list ) {
            list1.add( toDTO( detalle ) );
        }

        return list1;
    }

    private Long detalleTiendaId(Detalle detalle) {
        if ( detalle == null ) {
            return null;
        }
        Tienda tienda = detalle.getTienda();
        if ( tienda == null ) {
            return null;
        }
        Long id = tienda.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private Long detalleServicioVehiculoId(Detalle detalle) {
        if ( detalle == null ) {
            return null;
        }
        Serviciovehiculo servicioVehiculo = detalle.getServicioVehiculo();
        if ( servicioVehiculo == null ) {
            return null;
        }
        Long id = servicioVehiculo.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private Long detalleEstadoId(Detalle detalle) {
        if ( detalle == null ) {
            return null;
        }
        Estado estado = detalle.getEstado();
        if ( estado == null ) {
            return null;
        }
        Long id = estado.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    protected Tienda detalleDTOToTienda(DetalleDTO detalleDTO) {
        if ( detalleDTO == null ) {
            return null;
        }

        Tienda.TiendaBuilder tienda = Tienda.builder();

        tienda.id( detalleDTO.getTiendaId() );

        return tienda.build();
    }

    protected Serviciovehiculo detalleDTOToServiciovehiculo(DetalleDTO detalleDTO) {
        if ( detalleDTO == null ) {
            return null;
        }

        Serviciovehiculo.ServiciovehiculoBuilder serviciovehiculo = Serviciovehiculo.builder();

        serviciovehiculo.id( detalleDTO.getServicioVehiculoId() );

        return serviciovehiculo.build();
    }

    protected Estado detalleDTOToEstado(DetalleDTO detalleDTO) {
        if ( detalleDTO == null ) {
            return null;
        }

        Estado.EstadoBuilder estado = Estado.builder();

        estado.id( detalleDTO.getEstadoId() );

        return estado.build();
    }
}
