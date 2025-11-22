package com.example.Requerimiento.dto;


import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DetalleDTO {
    private Long id;
    private Long tiendaId;
    private BigDecimal volumen;
    private Long servicioVehiculoId;
    private Long estadoId;
}

