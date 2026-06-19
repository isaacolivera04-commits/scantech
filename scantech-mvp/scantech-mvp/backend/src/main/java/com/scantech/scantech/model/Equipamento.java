package com.scantech.scantech.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "equipamentos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Equipamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String hostname;

    @Column(length = 50)
    private String ip;

    @Column(length = 50)
    private String sistema;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private StatusEquipamento status;

    // Métricas básicas para o dashboard
    private Double cpuUso;     // percentual
    private Double ramUso;     // percentual
    private Double discoUso;   // percentual
}
