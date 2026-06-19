package com.scantech.scantech.controller;

import com.scantech.scantech.model.Alerta;
import com.scantech.scantech.repository.AlertaRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alertas")
public class AlertaController {

    private final AlertaRepository alertaRepository;

    public AlertaController(AlertaRepository alertaRepository) {
        this.alertaRepository = alertaRepository;
    }

    @GetMapping
    public List<Alerta> listar() {
        return alertaRepository.findAll();
    }

    @GetMapping("/abertos")
    public List<Alerta> listarAbertos() {
        return alertaRepository.findByResolvidoFalse();
    }

    @PostMapping
    public ResponseEntity<Alerta> criar(@Valid @RequestBody Alerta alerta) {
        Alerta salvo = alertaRepository.save(alerta);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @PutMapping("/{id}/resolver")
    public ResponseEntity<Alerta> resolver(@PathVariable Long id) {
        return alertaRepository.findById(id)
                .map(alerta -> {
                    alerta.setResolvido(true);
                    return ResponseEntity.ok(alertaRepository.save(alerta));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        if (!alertaRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        alertaRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
