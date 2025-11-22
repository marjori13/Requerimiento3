package com.example.Requerimiento.service.general.impl;

import com.example.Requerimiento.dto.ServiciovehiculoDTO;
import com.example.Requerimiento.entity.*;
import com.example.Requerimiento.mapper.ServiciovehiculoMapper;
import com.example.Requerimiento.repository.ServiciovehiculoRepository;
import com.example.Requerimiento.service.general.service.ServiciovehiculoService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ServiciovehiculoServiceImpl implements ServiciovehiculoService {

    private final ServiciovehiculoRepository serviciovehiculoRepository;
    private final ServiciovehiculoMapper serviciovehiculoMapper;

    public ServiciovehiculoServiceImpl(ServiciovehiculoRepository serviciovehiculoRepository,
                                       ServiciovehiculoMapper serviciovehiculoMapper) {
        this.serviciovehiculoRepository = serviciovehiculoRepository;
        this.serviciovehiculoMapper = serviciovehiculoMapper;
    }

    @Override
    public ServiciovehiculoDTO create(ServiciovehiculoDTO dto) throws ServiceException {
        try {
            Serviciovehiculo entity = serviciovehiculoMapper.toEntity(dto);

            // Relaciones ManyToOne → entidades fantasma con solo ID
            Servicio servicio = new Servicio();
            servicio.setId(dto.getServicioId());
            entity.setServicio(servicio);

            Vehiculo vehiculo = new Vehiculo();
            vehiculo.setId(dto.getVehiculoId());
            entity.setVehiculo(vehiculo);

            Chofer chofer = new Chofer();
            chofer.setId(dto.getChoferId());
            entity.setChofer(chofer);

            Almacen almacen = new Almacen();
            almacen.setId(dto.getAlmacenId());
            entity.setAlmacen(almacen);

            Estado estado = new Estado();
            estado.setId(dto.getEstadoId());
            entity.setEstado(estado);

            entity = serviciovehiculoRepository.save(entity);
            return serviciovehiculoMapper.toDTO(entity);

        } catch (Exception ex) {
            throw new ServiceException("Error al crear ServicioVehiculo: " + ex.getMessage());
        }
    }

    @Override
    public ServiciovehiculoDTO update(Long id, ServiciovehiculoDTO dto) throws ServiceException {
        try {
            Serviciovehiculo entity = serviciovehiculoRepository.findById(id)
                    .orElseThrow(() -> new ServiceException("ServicioVehiculo no encontrado con id " + id));

            // Actualizar relaciones
            Servicio servicio = new Servicio();
            servicio.setId(dto.getServicioId());
            entity.setServicio(servicio);

            Vehiculo vehiculo = new Vehiculo();
            vehiculo.setId(dto.getVehiculoId());
            entity.setVehiculo(vehiculo);

            Chofer chofer = new Chofer();
            chofer.setId(dto.getChoferId());
            entity.setChofer(chofer);

            Almacen almacen = new Almacen();
            almacen.setId(dto.getAlmacenId());
            entity.setAlmacen(almacen);

            Estado estado = new Estado();
            estado.setId(dto.getEstadoId());
            entity.setEstado(estado);

            // Actualizar datos simples
            entity.setVolumenT(dto.getVolumenT());
            entity.setHoraLlegada(dto.getHoraLlegada());
            entity.setHoraSalida(dto.getHoraSalida());

            entity = serviciovehiculoRepository.save(entity);
            return serviciovehiculoMapper.toDTO(entity);

        } catch (Exception ex) {
            throw new ServiceException("Error al actualizar ServicioVehiculo: " + ex.getMessage());
        }
    }

    @Override
    public ServiciovehiculoDTO findById(Long id) throws ServiceException {
        try {
            Serviciovehiculo entity = serviciovehiculoRepository.findById(id)
                    .orElseThrow(() -> new ServiceException("ServicioVehiculo no encontrado con id " + id));

            return serviciovehiculoMapper.toDTO(entity);

        } catch (Exception ex) {
            throw new ServiceException("Error al obtener ServicioVehiculo: " + ex.getMessage());
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!serviciovehiculoRepository.existsById(id)) {
                throw new ServiceException("ServicioVehiculo no existe con id " + id);
            }
            serviciovehiculoRepository.deleteById(id);

        } catch (Exception ex) {
            throw new ServiceException("Error al eliminar ServicioVehiculo: " + ex.getMessage());
        }
    }

    @Override
    public List<ServiciovehiculoDTO> findAll() throws ServiceException {
        try {
            return serviciovehiculoMapper.toDTOs(serviciovehiculoRepository.findAll());

        } catch (Exception ex) {
            throw new ServiceException("Error al listar ServicioVehiculo: " + ex.getMessage());
        }
    }
}
