package com.example.Requerimiento.controller.general;

import com.example.Requerimiento.dto.DocumentodetalleDTO;
import com.example.Requerimiento.service.general.service.DocumentodetalleService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/documentosdetalles")
@CrossOrigin(origins = "http://localhost:4200")
public class DocumentodetalleController {
    private final DocumentodetalleService documentoDetalleService;

    public DocumentodetalleController(DocumentodetalleService documentoDetalleService) {
        this.documentoDetalleService = documentoDetalleService;
    }
    @GetMapping
    public ResponseEntity<List<DocumentodetalleDTO>> listAll() throws ServiceException {
        return ResponseEntity.ok(documentoDetalleService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DocumentodetalleDTO> read(@PathVariable Long id) throws ServiceException {
        return ResponseEntity.ok(documentoDetalleService.findById(id));
    }

    @PostMapping
    public ResponseEntity<DocumentodetalleDTO> create(@RequestBody DocumentodetalleDTO dto) throws ServiceException {
        DocumentodetalleDTO created = documentoDetalleService.create(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DocumentodetalleDTO> update(@PathVariable Long id, @RequestBody DocumentodetalleDTO dto) throws ServiceException {
        return ResponseEntity.ok(documentoDetalleService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) throws ServiceException {
        documentoDetalleService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
