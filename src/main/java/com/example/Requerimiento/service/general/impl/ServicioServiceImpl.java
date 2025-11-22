package com.example.Requerimiento.service.general.impl;

import com.example.Requerimiento.dto.ServicioDTO;
import com.example.Requerimiento.entity.Estado;
import com.example.Requerimiento.entity.Servicio;
import com.example.Requerimiento.mapper.ServicioMapper;
import com.example.Requerimiento.repository.EstadoRepository;
import com.example.Requerimiento.repository.ServicioRepository;
import com.example.Requerimiento.service.exception.ServiceException;
import com.example.Requerimiento.service.general.service.ServicioService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServicioServiceImpl implements ServicioService {

    private final ServicioRepository servicioRepository;
    private final EstadoRepository estadoRepository;
    private final ServicioMapper mapper;

    public ServicioServiceImpl(ServicioRepository servicioRepository,
                               EstadoRepository estadoRepository,
                               ServicioMapper mapper) {
        this.servicioRepository = servicioRepository;
        this.estadoRepository = estadoRepository;
        this.mapper = mapper;
    }

    @Override
    public ServicioDTO create(ServicioDTO dto) throws ServiceException {
        try {
            Servicio entity = mapper.toEntity(dto);

            // Cargar Estado desde BD
            Estado estado = estadoRepository.findById(dto.getEstadoId())
                    .orElseThrow(() -> new ServiceException("Estado no encontrado con id " + dto.getEstadoId()));

            entity.setEstado(estado);

            entity = servicioRepository.save(entity);
            return mapper.toDTO(entity);

        } catch (Exception ex) {
            throw new ServiceException("Error al crear Servicio: " + ex.getMessage());
        }
    }

    @Override
    public ServicioDTO update(Long id, ServicioDTO dto) throws ServiceException {
        try {
            Servicio entity = servicioRepository.findById(id)
                    .orElseThrow(() -> new ServiceException("Servicio no encontrado con id " + id));

            Estado estado = estadoRepository.findById(dto.getEstadoId())
                    .orElseThrow(() -> new ServiceException("Estado no encontrado con id " + dto.getEstadoId()));

            // Mapeo desde DTO → entity
            Servicio updated = mapper.toEntity(dto);
            updated.setId(entity.getId());
            updated.setServicioVehiculos(entity.getServicioVehiculos());
            updated.setEstado(estado);

            entity = servicioRepository.save(entity);
            return mapper.toDTO(entity);

        } catch (Exception ex) {
            throw new ServiceException("Error al actualizar Servicio: " + ex.getMessage());
        }
    }

    @Override
    public ServicioDTO findById(Long id) throws ServiceException {
        try {
            Servicio entity = servicioRepository.findById(id)
                    .orElseThrow(() -> new ServiceException("Servicio no encontrado con id " + id));

            return mapper.toDTO(entity);

        } catch (Exception ex) {
            throw new ServiceException("Error al obtener Servicio: " + ex.getMessage());
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!servicioRepository.existsById(id)) {
                throw new ServiceException("Servicio no existe con id " + id);
            }

            servicioRepository.deleteById(id);

        } catch (Exception ex) {
            throw new ServiceException("Error al eliminar Servicio: " + ex.getMessage());
        }
    }

    @Override
    public List<ServicioDTO> findAll() throws ServiceException {
        try {
            return mapper.toDTOs(servicioRepository.findAll());

        } catch (Exception ex) {
            throw new ServiceException("Error al listar Servicios: " + ex.getMessage());
        }
    }
}