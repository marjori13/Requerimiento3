package com.example.Requerimiento.mapper;

import com.example.Requerimiento.dto.ServiciovehiculoDTO;
import com.example.Requerimiento.entity.Almacen;
import com.example.Requerimiento.entity.Chofer;
import com.example.Requerimiento.entity.Estado;
import com.example.Requerimiento.entity.Servicio;
import com.example.Requerimiento.entity.Serviciovehiculo;
import com.example.Requerimiento.entity.Vehiculo;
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
public class ServiciovehiculoMapperImpl implements ServiciovehiculoMapper {

    @Override
    public ServiciovehiculoDTO toDTO(Serviciovehiculo serviciovehiculo) {
        if ( serviciovehiculo == null ) {
            return null;
        }

        ServiciovehiculoDTO.ServiciovehiculoDTOBuilder serviciovehiculoDTO = ServiciovehiculoDTO.builder();

        serviciovehiculoDTO.servicioId( serviciovehiculoServicioId( serviciovehiculo ) );
        serviciovehiculoDTO.vehiculoId( serviciovehiculoVehiculoId( serviciovehiculo ) );
        serviciovehiculoDTO.choferId( serviciovehiculoChoferId( serviciovehiculo ) );
        serviciovehiculoDTO.almacenId( serviciovehiculoAlmacenId( serviciovehiculo ) );
        serviciovehiculoDTO.estadoId( serviciovehiculoEstadoId( serviciovehiculo ) );
        serviciovehiculoDTO.id( serviciovehiculo.getId() );
        serviciovehiculoDTO.volumenT( serviciovehiculo.getVolumenT() );
        serviciovehiculoDTO.horaLlegada( serviciovehiculo.getHoraLlegada() );
        serviciovehiculoDTO.horaSalida( serviciovehiculo.getHoraSalida() );

        return serviciovehiculoDTO.build();
    }

    @Override
    public Serviciovehiculo toEntity(ServiciovehiculoDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Serviciovehiculo.ServiciovehiculoBuilder serviciovehiculo = Serviciovehiculo.builder();

        serviciovehiculo.servicio( serviciovehiculoDTOToServicio( dto ) );
        serviciovehiculo.vehiculo( serviciovehiculoDTOToVehiculo( dto ) );
        serviciovehiculo.chofer( serviciovehiculoDTOToChofer( dto ) );
        serviciovehiculo.almacen( serviciovehiculoDTOToAlmacen( dto ) );
        serviciovehiculo.estado( serviciovehiculoDTOToEstado( dto ) );
        serviciovehiculo.id( dto.getId() );
        serviciovehiculo.volumenT( dto.getVolumenT() );
        serviciovehiculo.horaLlegada( dto.getHoraLlegada() );
        serviciovehiculo.horaSalida( dto.getHoraSalida() );

        return serviciovehiculo.build();
    }

    @Override
    public List<ServiciovehiculoDTO> toDTOs(List<Serviciovehiculo> list) {
        if ( list == null ) {
            return null;
        }

        List<ServiciovehiculoDTO> list1 = new ArrayList<ServiciovehiculoDTO>( list.size() );
        for ( Serviciovehiculo serviciovehiculo : list ) {
            list1.add( toDTO( serviciovehiculo ) );
        }

        return list1;
    }

    private Long serviciovehiculoServicioId(Serviciovehiculo serviciovehiculo) {
        if ( serviciovehiculo == null ) {
            return null;
        }
        Servicio servicio = serviciovehiculo.getServicio();
        if ( servicio == null ) {
            return null;
        }
        Long id = servicio.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private Long serviciovehiculoVehiculoId(Serviciovehiculo serviciovehiculo) {
        if ( serviciovehiculo == null ) {
            return null;
        }
        Vehiculo vehiculo = serviciovehiculo.getVehiculo();
        if ( vehiculo == null ) {
            return null;
        }
        Long id = vehiculo.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private Long serviciovehiculoChoferId(Serviciovehiculo serviciovehiculo) {
        if ( serviciovehiculo == null ) {
            return null;
        }
        Chofer chofer = serviciovehiculo.getChofer();
        if ( chofer == null ) {
            return null;
        }
        Long id = chofer.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private Long serviciovehiculoAlmacenId(Serviciovehiculo serviciovehiculo) {
        if ( serviciovehiculo == null ) {
            return null;
        }
        Almacen almacen = serviciovehiculo.getAlmacen();
        if ( almacen == null ) {
            return null;
        }
        Long id = almacen.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private Long serviciovehiculoEstadoId(Serviciovehiculo serviciovehiculo) {
        if ( serviciovehiculo == null ) {
            return null;
        }
        Estado estado = serviciovehiculo.getEstado();
        if ( estado == null ) {
            return null;
        }
        Long id = estado.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    protected Servicio serviciovehiculoDTOToServicio(ServiciovehiculoDTO serviciovehiculoDTO) {
        if ( serviciovehiculoDTO == null ) {
            return null;
        }

        Servicio.ServicioBuilder servicio = Servicio.builder();

        servicio.id( serviciovehiculoDTO.getServicioId() );

        return servicio.build();
    }

    protected Vehiculo serviciovehiculoDTOToVehiculo(ServiciovehiculoDTO serviciovehiculoDTO) {
        if ( serviciovehiculoDTO == null ) {
            return null;
        }

        Vehiculo.VehiculoBuilder vehiculo = Vehiculo.builder();

        vehiculo.id( serviciovehiculoDTO.getVehiculoId() );

        return vehiculo.build();
    }

    protected Chofer serviciovehiculoDTOToChofer(ServiciovehiculoDTO serviciovehiculoDTO) {
        if ( serviciovehiculoDTO == null ) {
            return null;
        }

        Chofer.ChoferBuilder chofer = Chofer.builder();

        chofer.id( serviciovehiculoDTO.getChoferId() );

        return chofer.build();
    }

    protected Almacen serviciovehiculoDTOToAlmacen(ServiciovehiculoDTO serviciovehiculoDTO) {
        if ( serviciovehiculoDTO == null ) {
            return null;
        }

        Almacen.AlmacenBuilder almacen = Almacen.builder();

        almacen.id( serviciovehiculoDTO.getAlmacenId() );

        return almacen.build();
    }

    protected Estado serviciovehiculoDTOToEstado(ServiciovehiculoDTO serviciovehiculoDTO) {
        if ( serviciovehiculoDTO == null ) {
            return null;
        }

        Estado.EstadoBuilder estado = Estado.builder();

        estado.id( serviciovehiculoDTO.getEstadoId() );

        return estado.build();
    }
}
