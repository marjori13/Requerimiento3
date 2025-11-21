package com.example.Requerimiento.controller.general;

import com.example.Requerimiento.dto.VehiculoDTO;
import com.example.Requerimiento.service.exception.ServiceException;
import com.example.Requerimiento.service.general.service.VehiculoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/vehiculos")
@CrossOrigin(origins = "http://localhost:4200")
public class VehiculoController {
    private final VehiculoService vehiculoService;

    public VehiculoController(VehiculoService vehiculoService) {
        this.vehiculoService = vehiculoService;
    }
    @GetMapping
    public ResponseEntity<List<VehiculoDTO>> listAll() throws ServiceException {
        return ResponseEntity.ok(vehiculoService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<VehiculoDTO> read(@PathVariable Long id) throws ServiceException {
        return ResponseEntity.ok(vehiculoService.findById(id));
    }

    @PostMapping
    public ResponseEntity<VehiculoDTO> create(@RequestBody VehiculoDTO dto) throws ServiceException {
        VehiculoDTO created = vehiculoService.create(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<VehiculoDTO> update(@PathVariable Long id, @RequestBody VehiculoDTO dto) throws ServiceException {
        return ResponseEntity.ok(vehiculoService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) throws ServiceException {
        vehiculoService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
