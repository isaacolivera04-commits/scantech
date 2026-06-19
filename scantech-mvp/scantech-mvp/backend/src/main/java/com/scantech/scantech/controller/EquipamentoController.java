package com.scantech.scantech.controller;

import com.scantech.scantech.model.Equipamento;
import com.scantech.scantech.repository.EquipamentoRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/equipamentos")
public class EquipamentoController {

    private final EquipamentoRepository equipamentoRepository;

    public EquipamentoController(EquipamentoRepository equipamentoRepository) {
        this.equipamentoRepository = equipamentoRepository;
    }

    @GetMapping
    public List<Equipamento> listar() {
        return equipamentoRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Equipamento> buscarPorId(@PathVariable Long id) {
        return equipamentoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Equipamento> criar(@Valid @RequestBody Equipamento equipamento) {
        Equipamento salvo = equipamentoRepository.save(equipamento);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Equipamento> atualizar(@PathVariable Long id, @Valid @RequestBody Equipamento dados) {
        return equipamentoRepository.findById(id)
                .map(equipamento -> {
                    equipamento.setHostname(dados.getHostname());
                    equipamento.setIp(dados.getIp());
                    equipamento.setSistema(dados.getSistema());
                    equipamento.setStatus(dados.getStatus());
                    equipamento.setCpuUso(dados.getCpuUso());
                    equipamento.setRamUso(dados.getRamUso());
                    equipamento.setDiscoUso(dados.getDiscoUso());
                    return ResponseEntity.ok(equipamentoRepository.save(equipamento));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        if (!equipamentoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        equipamentoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
