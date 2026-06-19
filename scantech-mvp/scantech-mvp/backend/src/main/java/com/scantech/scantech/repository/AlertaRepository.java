package com.scantech.scantech.repository;

import com.scantech.scantech.model.Alerta;
import com.scantech.scantech.model.Severidade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AlertaRepository extends JpaRepository<Alerta, Long> {
    List<Alerta> findByResolvidoFalse();
    long countByResolvidoFalseAndSeveridade(Severidade severidade);
}
