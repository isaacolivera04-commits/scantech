package com.scantech.scantech.repository;

import com.scantech.scantech.model.Equipamento;
import com.scantech.scantech.model.StatusEquipamento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EquipamentoRepository extends JpaRepository<Equipamento, Long> {
    List<Equipamento> findByStatus(StatusEquipamento status);
    long countByStatus(StatusEquipamento status);
}
