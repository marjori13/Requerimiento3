package com.example.Requerimiento.service.general.impl;

import com.example.Requerimiento.dto.AlmacenDTO;
import com.example.Requerimiento.entity.Almacen;
import com.example.Requerimiento.mapper.AlmacenMapper;
import com.example.Requerimiento.repository.AlmacenRepository;
import com.example.Requerimiento.service.general.service.AlmacenService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlmacenServiceImpl implements AlmacenService {


    private final AlmacenRepository almacenRepository;
    private final AlmacenMapper almacenMapper;

    public AlmacenServiceImpl(AlmacenRepository almacenRepository, AlmacenMapper almacenMapper) {
        this.almacenRepository = almacenRepository;
        this.almacenMapper = almacenMapper;
    }

    @Override
    public List<AlmacenDTO> findAll() throws ServiceException {
        try {
            return almacenMapper.toDTOList(almacenRepository.findAll());
        } catch (Exception e) {
            throw new ServiceException("Error al listar almacenes", e);
        }
    }

    @Override
    public AlmacenDTO findById(Long id) throws ServiceException {
        try {
            Almacen almacen = almacenRepository.findById(id)
                    .orElseThrow(() -> new ServiceException("Almacén no encontrado con ID: " + id));

            return almacenMapper.toDTO(almacen);

        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al buscar almacén", e);
        }
    }

    @Override
    public AlmacenDTO create(AlmacenDTO dto) throws ServiceException {
        try {
            Almacen almacen = almacenMapper.toEntity(dto);
            Almacen saved = almacenRepository.save(almacen);
            return almacenMapper.toDTO(saved);
        } catch (Exception e) {
            throw new ServiceException("Error al crear almacén", e);
        }
    }

    @Override
    public AlmacenDTO update(Long id, AlmacenDTO dto) throws ServiceException {
        try {
            Almacen almacen = almacenRepository.findById(id)
                    .orElseThrow(() -> new ServiceException("Almacén no encontrado con ID: " + id));

            almacen.setNombre(dto.getNombre());

            Almacen updated = almacenRepository.save(almacen);
            return almacenMapper.toDTO(updated);
        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar almacén", e);
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!almacenRepository.existsById(id)) {
                throw new ServiceException("Almacén no encontrado con ID: " + id);
            }
            almacenRepository.deleteById(id);
        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar almacén", e);
        }
    }
}
