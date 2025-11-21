package com.example.Requerimiento.controller.general;

import com.example.Requerimiento.dto.DetalleDTO;
import com.example.Requerimiento.service.general.service.DetalleService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/detalles")
@CrossOrigin(origins = "http://localhost:4200")
public class DetalleController {

    private final DetalleService detalleService;

    public DetalleController(DetalleService detalleService) {
        this.detalleService = detalleService;
    }
    @GetMapping
    public ResponseEntity<List<DetalleDTO>> listAll() throws ServiceException {
        return ResponseEntity.ok(detalleService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DetalleDTO> read(@PathVariable Long id) throws ServiceException {
        return ResponseEntity.ok(detalleService.findById(id));
    }

    @PostMapping
    public ResponseEntity<DetalleDTO> create(@RequestBody DetalleDTO dto) throws ServiceException {
        DetalleDTO created = detalleService.create(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DetalleDTO> update(@PathVariable Long id, @RequestBody DetalleDTO dto) throws ServiceException {
        return ResponseEntity.ok(detalleService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) throws ServiceException {
        detalleService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
