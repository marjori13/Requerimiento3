package com.example.Requerimiento.service.general.impl;

import com.example.Requerimiento.controller.error.ResourceNotFoundException;
import com.example.Requerimiento.dto.VehiculoDTO;
import com.example.Requerimiento.entity.Vehiculo;
import com.example.Requerimiento.mapper.VehiculoMapper;
import com.example.Requerimiento.repository.EstadoRepository;
import com.example.Requerimiento.repository.VehiculoRepository;
import com.example.Requerimiento.service.general.service.VehiculoService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
public class VehiculoServiceImpl implements VehiculoService {

    private final VehiculoRepository vehiculoRepository;
    private final VehiculoMapper vehiculoMapper;
    private final EstadoRepository estadoRepository;

    public VehiculoServiceImpl(VehiculoRepository vehiculoRepository,
                               VehiculoMapper vehiculoMapper,
                               EstadoRepository estadoRepository
                               ) {
        this.vehiculoRepository = vehiculoRepository;
        this.vehiculoMapper = vehiculoMapper;
        this.estadoRepository = estadoRepository;

    }

    @Transactional
    @Override
    public VehiculoDTO create(VehiculoDTO dto) throws ServiceException {
        try {
            Vehiculo vehiculo = vehiculoMapper.toEntity(dto);

            vehiculo.setEstado(
                    estadoRepository.findById(dto.getEstadoId())
                            .orElseThrow(() -> new ResourceNotFoundException(
                                    "Estado no encontrado con ID: " + dto.getEstadoId()))
            );

            Vehiculo saved = vehiculoRepository.save(vehiculo);
            return vehiculoMapper.toDTO(saved);

        } catch (Exception e) {
            throw new ServiceException("Error al crear vehículo: " + e.getMessage(), e);
        }
    }

    @Transactional
    @Override
    public VehiculoDTO update(Long id, VehiculoDTO dto) throws ServiceException {
        try {
            Vehiculo vehiculo = vehiculoRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("No existe vehículo con ID: " + id));

            vehiculo.setPlaca(dto.getPlaca());
            vehiculo.setModelo(dto.getModelo());
            vehiculo.setCapacidad(dto.getCapacidad());
            vehiculo.setPrecio(dto.getPrecio());
            vehiculo.setAltura(dto.getAltura());

            vehiculo.setEstado(
                    estadoRepository.findById(dto.getEstadoId())
                            .orElseThrow(() -> new ResourceNotFoundException(
                                    "Estado no encontrado con ID: " + dto.getEstadoId()))
            );

            Vehiculo updated = vehiculoRepository.save(vehiculo);
            return vehiculoMapper.toDTO(updated);

        } catch (Exception e) {
            throw new ServiceException("Error al actualizar vehículo: " + e.getMessage(), e);
        }
    }

    @Transactional
    @Override
    public VehiculoDTO findById(Long id) throws ServiceException {
        Vehiculo vehiculo = vehiculoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehículo no encontrado con ID: " + id));

        return vehiculoMapper.toDTO(vehiculo);
    }

    @Transactional
    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!vehiculoRepository.existsById(id)) {
                throw new ResourceNotFoundException("No existe vehículo con ID: " + id);
            }
            vehiculoRepository.deleteById(id);

        } catch (DataIntegrityViolationException e) {
            throw new ServiceException("No se puede eliminar el vehículo porque está relacionado con otros registros", e);
        }
    }

    @Transactional
    @Override
    public List<VehiculoDTO> findAll() throws ServiceException {
        try {
            return vehiculoMapper.toDTOs(vehiculoRepository.findAll());
        } catch (Exception e) {
            throw new ServiceException("Error al listar vehículos: " + e.getMessage(), e);
        }
    }
}
