package com.example.Requerimiento.controller.general;


import com.example.Requerimiento.dto.ServiciovehiculoDTO;
import com.example.Requerimiento.service.general.service.ServiciovehiculoService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/serviciovehiculo")
@CrossOrigin(origins = "http://localhost:4200")
public class ServiciovehiculoController {
    private final ServiciovehiculoService servicioVehiculoService;

    public ServiciovehiculoController(ServiciovehiculoService servicioVehiculoService) {
        this.servicioVehiculoService = servicioVehiculoService;
    }
    @GetMapping
    public ResponseEntity<List<ServiciovehiculoDTO>> listAll() throws ServiceException {
        return ResponseEntity.ok(servicioVehiculoService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiciovehiculoDTO> read(@PathVariable Long id) throws ServiceException {
        return ResponseEntity.ok(servicioVehiculoService.findById(id));
    }

    @PostMapping
    public ResponseEntity<ServiciovehiculoDTO> create(@RequestBody ServiciovehiculoDTO dto) throws ServiceException {
        ServiciovehiculoDTO created = servicioVehiculoService.create(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServiciovehiculoDTO> update(@PathVariable Long id, @RequestBody ServiciovehiculoDTO dto) throws ServiceException {
        return ResponseEntity.ok(servicioVehiculoService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) throws ServiceException {
        servicioVehiculoService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
