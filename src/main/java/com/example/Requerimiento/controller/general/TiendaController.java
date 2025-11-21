package com.example.Requerimiento.controller.general;


import com.example.Requerimiento.dto.TiendaDTO;
import com.example.Requerimiento.service.general.service.TiendaService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tiendas")
@CrossOrigin(origins = "http://localhost:4200")
public class TiendaController {
    private final TiendaService tiendaService;

    public TiendaController(TiendaService tiendaService) {
        this.tiendaService = tiendaService;
    }
    @GetMapping
    public ResponseEntity<List<TiendaDTO>> listAll() throws ServiceException {
        return ResponseEntity.ok(tiendaService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TiendaDTO> read(@PathVariable Long id) throws ServiceException {
        return ResponseEntity.ok(tiendaService.findById(id));
    }

    @PostMapping
    public ResponseEntity<TiendaDTO> create(@RequestBody TiendaDTO dto) throws ServiceException {
        TiendaDTO created = tiendaService.create(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TiendaDTO> update(@PathVariable Long id, @RequestBody TiendaDTO dto) throws ServiceException {
        return ResponseEntity.ok(tiendaService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) throws ServiceException {
        tiendaService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
