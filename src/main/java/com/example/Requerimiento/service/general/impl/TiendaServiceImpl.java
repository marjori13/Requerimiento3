package com.example.Requerimiento.service.general.impl;

import com.example.Requerimiento.controller.error.ResourceNotFoundException;
import com.example.Requerimiento.dto.TiendaDTO;
import com.example.Requerimiento.entity.Tienda;
import com.example.Requerimiento.mapper.TiendaMapper;
import com.example.Requerimiento.repository.EstadoRepository;
import com.example.Requerimiento.repository.TiendaRepository;
import com.example.Requerimiento.service.general.service.TiendaService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
public class TiendaServiceImpl implements TiendaService {

    private final TiendaRepository tiendaRepository;
    private final TiendaMapper tiendaMapper;
    private final EstadoRepository estadoRepository;

    public TiendaServiceImpl(TiendaRepository tiendaRepository,
                             TiendaMapper tiendaMapper,
                             EstadoRepository estadoRepository)
                            {
        this.tiendaRepository = tiendaRepository;
        this.tiendaMapper = tiendaMapper;
        this.estadoRepository = estadoRepository;

    }

    @Transactional
    @Override
    public TiendaDTO create(TiendaDTO dto) throws ServiceException {
        try {
            if (dto == null) {
                throw new IllegalArgumentException("La tienda no puede ser nula");
            }

            Tienda tienda = tiendaMapper.toEntity(dto);

            tienda.setEstado(
                    estadoRepository.findById(dto.getEstadoId())
                            .orElseThrow(() -> new ResourceNotFoundException(
                                    "Estado no encontrado con ID: " + dto.getEstadoId()))
            );

            Tienda saved = tiendaRepository.save(tienda);
            return tiendaMapper.toDTO(saved);

        } catch (Exception e) {
            throw new ServiceException("Error al crear la tienda: " + e.getMessage(), e);
        }
    }

    @Transactional
    @Override
    public TiendaDTO update(Long id, TiendaDTO dto) throws ServiceException {
        try {
            Tienda tienda = tiendaRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("No existe tienda con ID: " + id));

            tienda.setRuc(dto.getRuc());
            tienda.setRazonSocial(dto.getRazonSocial());
            tienda.setTelefono(dto.getTelefono());
            tienda.setDireccion(dto.getDireccion());
            tienda.setVhInicio(dto.getVhInicio());
            tienda.setVhFin(dto.getVhFin());

            tienda.setEstado(
                    estadoRepository.findById(dto.getEstadoId())
                            .orElseThrow(() -> new ResourceNotFoundException(
                                    "Estado no encontrado con ID: " + dto.getEstadoId()))
            );

            Tienda updated = tiendaRepository.save(tienda);
            return tiendaMapper.toDTO(updated);

        } catch (Exception e) {
            throw new ServiceException("Error al actualizar la tienda: " + e.getMessage(), e);
        }
    }

    @Transactional
    @Override
    public TiendaDTO findById(Long id) throws ServiceException {
        Tienda tienda = tiendaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tienda no encontrada con ID: " + id));

        return tiendaMapper.toDTO(tienda);
    }

    @Transactional
    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!tiendaRepository.existsById(id)) {
                throw new ResourceNotFoundException("No existe la tienda con ID: " + id);
            }
            tiendaRepository.deleteById(id);

        } catch (DataIntegrityViolationException e) {
            throw new ServiceException("No se puede eliminar la tienda porque tiene datos relacionados", e);
        }
    }

    @Transactional
    @Override
    public List<TiendaDTO> findAll() throws ServiceException {
        try {
            return tiendaMapper.toDTOs(tiendaRepository.findAll());
        } catch (Exception e) {
            throw new ServiceException("Error al listar las tiendas: " + e.getMessage(), e);
        }
    }
}
