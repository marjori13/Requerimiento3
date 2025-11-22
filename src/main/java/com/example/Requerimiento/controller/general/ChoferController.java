package com.example.Requerimiento.controller.general;


import com.example.Requerimiento.dto.ChoferDTO;
import com.example.Requerimiento.dto.VehiculoDTO;
import com.example.Requerimiento.service.exception.ServiceException;
import com.example.Requerimiento.service.general.service.ChoferService;
import com.example.Requerimiento.service.general.service.VehiculoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/choferes")
@CrossOrigin(origins = "http://localhost:4200")
public class ChoferController {
    private final ChoferService choferService;

    public ChoferController(ChoferService choferService) {
        this.choferService = choferService;
    }
    @GetMapping
    public ResponseEntity<List<ChoferDTO>> listAll() throws ServiceException {
        return ResponseEntity.ok(choferService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ChoferDTO> read(@PathVariable Long id) throws ServiceException {
        return ResponseEntity.ok(choferService.findById(id));
    }

    @PostMapping
    public ResponseEntity<ChoferDTO> create(@RequestBody ChoferDTO dto) throws ServiceException {
        ChoferDTO created = choferService.create(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ChoferDTO> update(@PathVariable Long id, @RequestBody ChoferDTO dto) throws ServiceException {
        return ResponseEntity.ok(choferService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) throws ServiceException {
        choferService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
