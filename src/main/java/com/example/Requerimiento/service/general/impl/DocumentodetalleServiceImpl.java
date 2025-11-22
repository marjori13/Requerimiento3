package com.example.Requerimiento.service.general.impl;

import com.example.Requerimiento.dto.DocumentodetalleDTO;
import com.example.Requerimiento.entity.Detalle;
import com.example.Requerimiento.entity.Documentodetalle;
import com.example.Requerimiento.entity.Estado;
import com.example.Requerimiento.entity.Tipodocumento;
import com.example.Requerimiento.mapper.DocumentodetalleMapper;
import com.example.Requerimiento.repository.DocumentodetalleRepository;
import com.example.Requerimiento.service.general.service.DocumentodetalleService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class DocumentodetalleServiceImpl implements DocumentodetalleService {

    private final DocumentodetalleRepository repository;
    private final DocumentodetalleMapper mapper;

    public DocumentodetalleServiceImpl(DocumentodetalleRepository repository,
                                       DocumentodetalleMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public DocumentodetalleDTO create(DocumentodetalleDTO dto) throws ServiceException {
        try {
            Documentodetalle entity = mapper.toEntity(dto);
            entity = repository.save(entity);
            return mapper.toDTO(entity);
        } catch (Exception ex) {
            throw new ServiceException("Error al crear Documentodetalle: " + ex.getMessage());
        }
    }

    @Override
    public DocumentodetalleDTO update(Long id, DocumentodetalleDTO dto) throws ServiceException {
        try {
            Documentodetalle entity = repository.findById(id)
                    .orElseThrow(() -> new ServiceException("Documentodetalle no encontrado con id " + id));

            // Actualización manual de campos
            entity.getTipoDocumento().setId(dto.getTipoDocumentoId());
            entity.setObservacion(dto.getObservacion());
            entity.getDetalle().setId(dto.getDetalleId());
            entity.setUrl1(dto.getUrl1());
            entity.setFecha1(dto.getFecha1());
            entity.setUrl2(dto.getUrl2());
            entity.setFecha2(dto.getFecha2());
            entity.getEstado().setId(dto.getEstadoId());

            entity = repository.save(entity);
            return mapper.toDTO(entity);

        } catch (Exception ex) {
            throw new ServiceException("Error al actualizar Documentodetalle: " + ex.getMessage());
        }
    }

    @Override
    public DocumentodetalleDTO findById(Long id) throws ServiceException {
        try {
            Documentodetalle entity = repository.findById(id)
                    .orElseThrow(() -> new ServiceException("Documentodetalle no encontrado con id " + id));

            return mapper.toDTO(entity);

        } catch (Exception ex) {
            throw new ServiceException("Error al buscar Documentodetalle: " + ex.getMessage());
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!repository.existsById(id)) {
                throw new ServiceException("Documentodetalle no encontrado con id " + id);
            }
            repository.deleteById(id);
        } catch (Exception ex) {
            throw new ServiceException("Error al eliminar Documentodetalle: " + ex.getMessage());
        }
    }

    @Override
    public List<DocumentodetalleDTO> findAll() throws ServiceException {
        try {
            return mapper.toDTOs(repository.findAll());
        } catch (Exception ex) {
            throw new ServiceException("Error al listar Documentodetalle: " + ex.getMessage());
        }
    }
}

