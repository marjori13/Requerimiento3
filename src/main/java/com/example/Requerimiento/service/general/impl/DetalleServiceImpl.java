package com.example.Requerimiento.service.general.impl;

import com.example.Requerimiento.dto.DetalleDTO;
import com.example.Requerimiento.entity.Detalle;
import com.example.Requerimiento.mapper.DetalleMapper;
import com.example.Requerimiento.repository.DetalleRepository;
import com.example.Requerimiento.repository.EstadoRepository;
import com.example.Requerimiento.repository.ServiciovehiculoRepository;
import com.example.Requerimiento.repository.TiendaRepository;
import com.example.Requerimiento.service.general.service.DetalleService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class DetalleServiceImpl implements DetalleService {

    private final DetalleRepository detalleRepository;
    private final DetalleMapper detalleMapper;
    private final TiendaRepository tiendaRepository;
    private final ServiciovehiculoRepository serviciovehiculoRepository;
    private final EstadoRepository estadoRepository;

    public DetalleServiceImpl(
            DetalleRepository detalleRepository,
            DetalleMapper detalleMapper,
            TiendaRepository tiendaRepository,
            ServiciovehiculoRepository serviciovehiculoRepository,
            EstadoRepository estadoRepository
    ) {
        this.detalleRepository = detalleRepository;
        this.detalleMapper = detalleMapper;
        this.tiendaRepository = tiendaRepository;
        this.serviciovehiculoRepository = serviciovehiculoRepository;
        this.estadoRepository = estadoRepository;
    }

    @Override
    public List<DetalleDTO> findAll() throws ServiceException {
        try {
            return detalleMapper.toDTOs(detalleRepository.findAll());
        } catch (Exception e) {
            throw new ServiceException("Error al listar detalles", e);
        }
    }

    @Override
    public DetalleDTO findById(Long id) throws ServiceException {
        try {
            Detalle detalle = detalleRepository.findById(id)
                    .orElseThrow(() -> new ServiceException("Detalle no encontrado con ID: " + id));

            return detalleMapper.toDTO(detalle);

        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al buscar detalle", e);
        }
    }

    @Override
    public DetalleDTO create(DetalleDTO dto) throws ServiceException {
        try {
            Detalle detalle = detalleMapper.toEntity(dto);

            // Set Tienda
            detalle.setTienda(
                    tiendaRepository.findById(dto.getTiendaId())
                            .orElseThrow(() -> new ServiceException("Tienda no encontrada con ID: " + dto.getTiendaId()))
            );

            // Set ServicioVehiculo
            detalle.setServicioVehiculo(
                    serviciovehiculoRepository.findById(dto.getServicioVehiculoId())
                            .orElseThrow(() -> new ServiceException("ServicioVehiculo no encontrado con ID: " + dto.getServicioVehiculoId()))
            );

            // Set Estado
            detalle.setEstado(
                    estadoRepository.findById(dto.getEstadoId())
                            .orElseThrow(() -> new ServiceException("Estado no encontrado con ID: " + dto.getEstadoId()))
            );

            Detalle saved = detalleRepository.save(detalle);
            return detalleMapper.toDTO(saved);

        } catch (Exception e) {
            throw new ServiceException("Error al crear detalle", e);
        }
    }

    @Override
    public DetalleDTO update(Long id, DetalleDTO dto) throws ServiceException {
        try {
            Detalle detalle = detalleRepository.findById(id)
                    .orElseThrow(() -> new ServiceException("Detalle no encontrado con ID: " + id));

            detalle.setVolumen(dto.getVolumen());

            // Update Tienda
            detalle.setTienda(
                    tiendaRepository.findById(dto.getTiendaId())
                            .orElseThrow(() -> new ServiceException("Tienda no encontrada con ID: " + dto.getTiendaId()))
            );

            // Update ServicioVehiculo
            detalle.setServicioVehiculo(
                    serviciovehiculoRepository.findById(dto.getServicioVehiculoId())
                            .orElseThrow(() -> new ServiceException("ServicioVehiculo no encontrado con ID: " + dto.getServicioVehiculoId()))
            );

            // Update Estado
            detalle.setEstado(
                    estadoRepository.findById(dto.getEstadoId())
                            .orElseThrow(() -> new ServiceException("Estado no encontrado con ID: " + dto.getEstadoId()))
            );

            Detalle updated = detalleRepository.save(detalle);
            return detalleMapper.toDTO(updated);

        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar detalle", e);
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!detalleRepository.existsById(id)) {
                throw new ServiceException("Detalle no encontrado con ID: " + id);
            }
            detalleRepository.deleteById(id);

        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar detalle", e);
        }
    }
}
