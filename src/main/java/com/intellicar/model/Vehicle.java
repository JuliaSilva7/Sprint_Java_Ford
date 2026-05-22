package com.intellicar.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "veiculos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Dados principais obrigatórios do desafio Ford
    private String marca;
    private String modelo;
    private String versao;
    private Integer anoModelo;
    private Double preco;

    // Especificações técnicas padronizadas
    private String motor;
    private String potencia;
    private String torque;
    private String transmissao;
    private String tracao;
    private String combustivel;
    private String aceleracao;
    private String rodasPneus;
    private String farois;

    // Controle da análise
    private String fonteUrl;
    private String status;
    private String observacao;

    private LocalDateTime criadoEm;
    private LocalDateTime atualizadoEm;

    @PrePersist
    public void aoCriar() {
        criadoEm = LocalDateTime.now();
        atualizadoEm = LocalDateTime.now();

        if (status == null || status.isBlank()) {
            status = "Disponível";
        }
    }

    @PreUpdate
    public void aoAtualizar() {
        atualizadoEm = LocalDateTime.now();
    }
}
