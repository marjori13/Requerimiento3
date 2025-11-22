package com.example.Requerimiento.controller.general;

import com.example.Requerimiento.dto.AlmacenDTO;
import com.example.Requerimiento.dto.VehiculoDTO;
import com.example.Requerimiento.service.exception.ServiceException;
import com.example.Requerimiento.service.general.service.AlmacenService;
import com.example.Requerimiento.service.general.service.VehiculoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/almacenes")
@CrossOrigin(origins = "http://localhost:4200")
public class AlmacenController {
    private final AlmacenService almacenService;

    public AlmacenController(AlmacenService almacenService) {
        this.almacenService = almacenService;
    }
    @GetMapping
    public ResponseEntity<List<AlmacenDTO>> listAll() throws ServiceException {
        return ResponseEntity.ok(almacenService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AlmacenDTO> read(@PathVariable Long id) throws ServiceException {
        return ResponseEntity.ok(almacenService.findById(id));
    }

    @PostMapping
    public ResponseEntity<AlmacenDTO> create(@RequestBody AlmacenDTO dto) throws ServiceException {
        AlmacenDTO created = almacenService.create(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AlmacenDTO> update(@PathVariable Long id, @RequestBody AlmacenDTO dto) throws ServiceException {
        return ResponseEntity.ok(almacenService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) throws ServiceException {
        almacenService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
