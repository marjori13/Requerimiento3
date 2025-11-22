package com.example.Requerimiento.service.general.impl;

import com.example.Requerimiento.controller.error.ResourceNotFoundException;
import com.example.Requerimiento.dto.TipodocumentoDTO;
import com.example.Requerimiento.entity.Tipodocumento;
import com.example.Requerimiento.mapper.TipodocumentoMapper;
import com.example.Requerimiento.repository.TipodocumentoRepository;
import com.example.Requerimiento.service.general.service.TipodocumentoService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Service
public class TipodocumentoServiceImpl implements TipodocumentoService{


    private final TipodocumentoRepository repository;
    private final TipodocumentoMapper tipodocumentoMapper;

    public TipodocumentoServiceImpl(TipodocumentoRepository repository,
                                    TipodocumentoMapper tipodocumentoMapper) {
        this.repository = repository;
        this.tipodocumentoMapper = tipodocumentoMapper;
    }

    @Transactional
    @Override
    public TipodocumentoDTO create(TipodocumentoDTO dto) throws ServiceException {
        try {
            Tipodocumento entity = tipodocumentoMapper.toEntity(dto);
            Tipodocumento saved = repository.save(entity);
            return tipodocumentoMapper.toDTO(saved);

        } catch (Exception e) {
            throw new ServiceException("Error al crear tipo de documento: " + e.getMessage(), e);
        }
    }

    @Transactional
    @Override
    public TipodocumentoDTO update(Long id, TipodocumentoDTO dto) throws ServiceException {
        try {
            Tipodocumento entity = repository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("No existe tipoDocumento con ID: " + id));

            entity.setTipo(dto.getTipo());

            Tipodocumento updated = repository.save(entity);
            return tipodocumentoMapper.toDTO(updated);

        } catch (Exception e) {
            throw new ServiceException("Error al actualizar tipoDocumento: " + e.getMessage(), e);
        }
    }

    @Transactional
    @Override
    public TipodocumentoDTO findById(Long id) throws ServiceException {
        Tipodocumento tipo = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("TipoDocumento no encontrado con ID: " + id));

        return tipodocumentoMapper.toDTO(tipo);
    }

    @Transactional
    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!repository.existsById(id)) {
                throw new ResourceNotFoundException("No existe tipoDocumento con ID: " + id);
            }
            repository.deleteById(id);

        } catch (DataIntegrityViolationException e) {
            throw new ServiceException("No se puede eliminar porque está relacionado con otros registros", e);
        }
    }

    @Transactional
    @Override
    public List<TipodocumentoDTO> findAll() throws ServiceException {
        try {
            return tipodocumentoMapper.toDTOList(repository.findAll());

        } catch (Exception e) {
            throw new ServiceException("Error al listar tipoDocumento: " + e.getMessage(), e);
        }
    }
}