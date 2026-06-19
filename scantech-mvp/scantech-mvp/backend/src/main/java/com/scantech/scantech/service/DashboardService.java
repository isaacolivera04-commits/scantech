package com.scantech.scantech.service;

import com.scantech.scantech.dto.DashboardResponse;
import com.scantech.scantech.model.Severidade;
import com.scantech.scantech.model.StatusEquipamento;
import com.scantech.scantech.repository.AlertaRepository;
import com.scantech.scantech.repository.EquipamentoRepository;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    private final EquipamentoRepository equipamentoRepository;
    private final AlertaRepository alertaRepository;

    public DashboardService(EquipamentoRepository equipamentoRepository, AlertaRepository alertaRepository) {
        this.equipamentoRepository = equipamentoRepository;
        this.alertaRepository = alertaRepository;
    }

    public DashboardResponse montarDashboard() {
        long online = equipamentoRepository.countByStatus(StatusEquipamento.ONLINE);
        long offline = equipamentoRepository.countByStatus(StatusEquipamento.OFFLINE);
        long atencao = equipamentoRepository.countByStatus(StatusEquipamento.ATENCAO);
        long total = online + offline + atencao;

        double percentualOnline = total == 0 ? 0 : (online * 100.0) / total;

        long alertasCriticos = alertaRepository.countByResolvidoFalseAndSeveridade(Severidade.CRITICO);
        long alertasAtencao = alertaRepository.countByResolvidoFalseAndSeveridade(Severidade.ATENCAO);

        return new DashboardResponse(
                total,
                online,
                offline,
                atencao,
                Math.round(percentualOnline * 10) / 10.0,
                alertasCriticos,
                alertasAtencao,
                equipamentoRepository.findAll()
        );
    }
}
