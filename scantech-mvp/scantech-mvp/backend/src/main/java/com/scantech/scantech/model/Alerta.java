package com.scantech.scantech.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "alertas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Alerta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "equipamento_id", nullable = false)
    private Equipamento equipamento;

    @Column(columnDefinition = "TEXT")
    private String descricao;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private Severidade severidade;

    @Column(name = "data_alerta")
    private LocalDateTime dataAlerta;

    @Column(nullable = false)
    private boolean resolvido = false;

    @PrePersist
    public void prePersist() {
        if (dataAlerta == null) {
            dataAlerta = LocalDateTime.now();
        }
    }
}
