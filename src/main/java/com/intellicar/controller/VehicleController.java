package com.intellicar.controller;

import com.intellicar.dto.VehicleDTO;
import com.intellicar.model.Vehicle;
import com.intellicar.service.VehicleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/veiculos")
@CrossOrigin("*")
public class VehicleController {

    private final VehicleService service;

    public VehicleController(VehicleService service) {
        this.service = service;
    }

    @GetMapping
    public List<Vehicle> listarTodos() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public Vehicle buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Vehicle criar(@RequestBody @Valid VehicleDTO dto) {
        return service.criar(dto);
    }

    @PutMapping("/{id}")
    public Vehicle atualizarCompleto(@PathVariable Long id,
                                     @RequestBody @Valid VehicleDTO dto) {
        return service.atualizar(id, dto);
    }

    @PatchMapping("/{id}")
    public Vehicle atualizar(@PathVariable Long id,
                             @RequestBody VehicleDTO dto) {
        return service.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}
