package com.example.Requerimiento.controller.general;

import com.example.Requerimiento.dto.TipodocumentoDTO;
import com.example.Requerimiento.service.general.service.TipodocumentoService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tipodocumentos")
@CrossOrigin(origins = "http://localhost:4200")
public class TipodocumentoController {
    private final TipodocumentoService tipoDocumentoService;

    public TipodocumentoController(TipodocumentoService tipoDocumentoService) {
        this.tipoDocumentoService = tipoDocumentoService;
    }

    @GetMapping
    public ResponseEntity<List<TipodocumentoDTO>> listAll() throws ServiceException {
        return ResponseEntity.ok(tipoDocumentoService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TipodocumentoDTO> read(@PathVariable Long id) throws ServiceException {
        TipodocumentoDTO dto = tipoDocumentoService.findById(id);
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<TipodocumentoDTO> create(@RequestBody TipodocumentoDTO tipoDocumentoDTO) throws ServiceException {
        TipodocumentoDTO created = tipoDocumentoService.create(tipoDocumentoDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TipodocumentoDTO> update(@PathVariable Long id, @RequestBody TipodocumentoDTO tipoDocumentoDTO) throws ServiceException {
        TipodocumentoDTO updated = tipoDocumentoService.update(id, tipoDocumentoDTO);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) throws ServiceException {
        tipoDocumentoService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
