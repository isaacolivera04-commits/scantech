package com.scantech.scantech.dto;

import com.scantech.scantech.model.Equipamento;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DashboardResponse {

    private long totalEquipamentos;
    private long equipamentosOnline;
    private long equipamentosOffline;
    private long equipamentosAtencao;

    private double percentualOnline;

    private long alertasCriticos;
    private long alertasAtencao;

    private List<Equipamento> equipamentos;
}
