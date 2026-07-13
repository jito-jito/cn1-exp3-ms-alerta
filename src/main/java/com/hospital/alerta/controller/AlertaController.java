package com.hospital.alerta.controller;

import com.hospital.alerta.model.AlertaMedicaEntity;
import com.hospital.alerta.repository.AlertaMedicaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/alertas")
public class AlertaController {

    @Autowired
    private AlertaMedicaRepository repository;

    @GetMapping
    public List<AlertaMedicaEntity> obtenerTodas() {
        return repository.findAll();
    }

    @GetMapping("/paciente/{idPaciente}")
    public List<AlertaMedicaEntity> obtenerPorPaciente(@PathVariable String idPaciente) {
        return repository.findByIdPaciente(idPaciente);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarAlerta(@PathVariable Long id) {
        Optional<AlertaMedicaEntity> alerta = repository.findById(id);
        if (alerta.isPresent()) {
            repository.deleteById(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
