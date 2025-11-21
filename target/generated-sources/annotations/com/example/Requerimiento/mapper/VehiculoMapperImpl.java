package com.example.Requerimiento.mapper;

import com.example.Requerimiento.dto.VehiculoDTO;
import com.example.Requerimiento.entity.Estado;
import com.example.Requerimiento.entity.Vehiculo;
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
public class VehiculoMapperImpl implements VehiculoMapper {

    @Override
    public VehiculoDTO toDTO(Vehiculo vehiculo) {
        if ( vehiculo == null ) {
            return null;
        }

        VehiculoDTO.VehiculoDTOBuilder vehiculoDTO = VehiculoDTO.builder();

        vehiculoDTO.estadoId( vehiculoEstadoId( vehiculo ) );
        vehiculoDTO.id( vehiculo.getId() );
        vehiculoDTO.placa( vehiculo.getPlaca() );
        vehiculoDTO.modelo( vehiculo.getModelo() );
        vehiculoDTO.capacidad( vehiculo.getCapacidad() );
        vehiculoDTO.precio( vehiculo.getPrecio() );
        vehiculoDTO.altura( vehiculo.getAltura() );

        return vehiculoDTO.build();
    }

    @Override
    public Vehiculo toEntity(VehiculoDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Vehiculo.VehiculoBuilder vehiculo = Vehiculo.builder();

        vehiculo.estado( vehiculoDTOToEstado( dto ) );
        vehiculo.id( dto.getId() );
        vehiculo.placa( dto.getPlaca() );
        vehiculo.modelo( dto.getModelo() );
        vehiculo.capacidad( dto.getCapacidad() );
        vehiculo.precio( dto.getPrecio() );
        vehiculo.altura( dto.getAltura() );

        return vehiculo.build();
    }

    @Override
    public List<VehiculoDTO> toDTOs(List<Vehiculo> list) {
        if ( list == null ) {
            return null;
        }

        List<VehiculoDTO> list1 = new ArrayList<VehiculoDTO>( list.size() );
        for ( Vehiculo vehiculo : list ) {
            list1.add( toDTO( vehiculo ) );
        }

        return list1;
    }

    private Long vehiculoEstadoId(Vehiculo vehiculo) {
        if ( vehiculo == null ) {
            return null;
        }
        Estado estado = vehiculo.getEstado();
        if ( estado == null ) {
            return null;
        }
        Long id = estado.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    protected Estado vehiculoDTOToEstado(VehiculoDTO vehiculoDTO) {
        if ( vehiculoDTO == null ) {
            return null;
        }

        Estado.EstadoBuilder estado = Estado.builder();

        estado.id( vehiculoDTO.getEstadoId() );

        return estado.build();
    }
}
