package com.example.Requerimiento.service.general.impl;

import com.example.Requerimiento.dto.EstadoDTO;
import com.example.Requerimiento.entity.Estado;
import com.example.Requerimiento.mapper.EstadoMapper;
import com.example.Requerimiento.repository.EstadoRepository;
import com.example.Requerimiento.service.general.service.EstadoService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class EstadoServiceImpl implements EstadoService {

    private final EstadoRepository estadoRepository;
    private final EstadoMapper mapper;

    public EstadoServiceImpl(EstadoRepository estadoRepository, EstadoMapper mapper) {
        this.estadoRepository = estadoRepository;
        this.mapper = mapper;
    }

    @Override
    public EstadoDTO create(EstadoDTO dto) throws ServiceException {
        try {
            Estado entity = mapper.toEntity(dto);
            entity = estadoRepository.save(entity);
            return mapper.toDTO(entity);

        } catch (Exception ex) {
            throw new ServiceException("Error al crear Estado: " + ex.getMessage());
        }
    }

    @Override
    public EstadoDTO update(Long id, EstadoDTO dto) throws ServiceException {
        try {
            Estado entity = estadoRepository.findById(id)
                    .orElseThrow(() -> new ServiceException("Estado no encontrado con id " + id));

            entity.setEstado(dto.getEstado());

            entity = estadoRepository.save(entity);
            return mapper.toDTO(entity);

        } catch (Exception ex) {
            throw new ServiceException("Error al actualizar Estado: " + ex.getMessage());
        }
    }

    @Override
    public EstadoDTO findById(Long id) throws ServiceException {
        try {
            Estado entity = estadoRepository.findById(id)
                    .orElseThrow(() -> new ServiceException("Estado no encontrado con id " + id));

            return mapper.toDTO(entity);

        } catch (Exception ex) {
            throw new ServiceException("Error al obtener Estado: " + ex.getMessage());
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!estadoRepository.existsById(id)) {
                throw new ServiceException("Estado no existe con id " + id);
            }
            estadoRepository.deleteById(id);

        } catch (Exception ex) {
            throw new ServiceException("Error al eliminar Estado: " + ex.getMessage());
        }
    }

    @Override
    public List<EstadoDTO> findAll() throws ServiceException {
        try {
            return mapper.toDTOList(estadoRepository.findAll());

        } catch (Exception ex) {
            throw new ServiceException("Error al listar Estados: " + ex.getMessage());
        }
    }
}
