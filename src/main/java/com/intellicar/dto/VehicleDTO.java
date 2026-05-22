package com.intellicar.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VehicleDTO {

    @NotBlank(message = "A marca é obrigatória")
    private String marca;

    @NotBlank(message = "O modelo é obrigatório")
    private String modelo;

    @NotBlank(message = "A versão é obrigatória")
    private String versao;

    @NotNull(message = "O ano/modelo é obrigatório")
    private Integer anoModelo;

    private Double preco;

    private String motor;
    private String potencia;
    private String torque;
    private String transmissao;
    private String tracao;
    private String combustivel;
    private String aceleracao;
    private String rodasPneus;
    private String farois;

    private String fonteUrl;
    private String status;
    private String observacao;
}
