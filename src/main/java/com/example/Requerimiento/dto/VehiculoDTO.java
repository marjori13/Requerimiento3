package com.example.Requerimiento.dto;


import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VehiculoDTO {
    private Long id;
    private String placa;
    private String modelo;
    private BigDecimal capacidad;
    private BigDecimal  precio;
    private Integer altura;
    private Long estadoId;
}

