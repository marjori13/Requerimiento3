package com.example.Requerimiento.service.general.impl;

import com.example.Requerimiento.dto.ChoferDTO;
import com.example.Requerimiento.entity.Chofer;
import com.example.Requerimiento.mapper.ChoferMapper;
import com.example.Requerimiento.repository.ChoferRepository;
import com.example.Requerimiento.repository.EstadoRepository;
import com.example.Requerimiento.service.general.service.ChoferService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;



@Service
public class ChoferServiceImpl implements ChoferService {


    private final ChoferRepository choferRepository;
    private final ChoferMapper choferMapper;
    private final EstadoRepository estadoRepository;


    public ChoferServiceImpl(
            ChoferRepository choferRepository,
            ChoferMapper choferMapper,
            EstadoRepository estadoRepository

    ) {
        this.choferRepository = choferRepository;
        this.choferMapper = choferMapper;
        this.estadoRepository = estadoRepository;

    }

    @Override
    public List<ChoferDTO> findAll() throws ServiceException {
        try {
            return choferMapper.toDTOList(choferRepository.findAll());
        } catch (Exception e) {
            throw new ServiceException("Error al listar choferes", e);
        }
    }

    @Override
    public ChoferDTO findById(Long id) throws ServiceException {
        try {
            Chofer chofer = choferRepository.findById(id)
                    .orElseThrow(() -> new ServiceException("Chofer no encontrado con ID: " + id));

            return choferMapper.toDTO(chofer);

        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al buscar chofer", e);
        }
    }

    @Override
    public ChoferDTO create(ChoferDTO dto) throws ServiceException {
        try {
            Chofer chofer = choferMapper.toEntity(dto);

            // Asignar estado
            chofer.setEstado(
                    estadoRepository.findById(dto.getEstadoId())
                            .orElseThrow(() -> new ServiceException("Estado no encontrado con ID: " + dto.getEstadoId()))
            );

            Chofer saved = choferRepository.save(chofer);
            return choferMapper.toDTO(saved);

        } catch (Exception e) {
            throw new ServiceException("Error al crear chofer", e);
        }
    }

    @Override
    public ChoferDTO update(Long id, ChoferDTO dto) throws ServiceException {
        try {
            Chofer chofer = choferRepository.findById(id)
                    .orElseThrow(() -> new ServiceException("Chofer no encontrado con ID: " + id));

            chofer.setNombres(dto.getNombres());
            chofer.setApellidos(dto.getApellidos());
            chofer.setNumLicencia(dto.getNumLicencia());
            chofer.setDni(dto.getDni());

            // Actualiza estado
            chofer.setEstado(
                    estadoRepository.findById(dto.getEstadoId())
                            .orElseThrow(() -> new ServiceException("Estado no encontrado con ID: " + dto.getEstadoId()))
            );

            Chofer updated = choferRepository.save(chofer);
            return choferMapper.toDTO(updated);

        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar chofer", e);
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!choferRepository.existsById(id)) {
                throw new ServiceException("Chofer no encontrado con ID: " + id);
            }
            choferRepository.deleteById(id);

        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar chofer", e);
        }
    }
}