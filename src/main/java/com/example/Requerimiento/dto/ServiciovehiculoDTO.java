package com.example.Requerimiento.dto;

import lombok.*;

import java.math.BigDecimal;
import java.security.Timestamp;
import java.time.LocalDateTime;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ServiciovehiculoDTO {
    private Long id;

    private Long servicioId;

    private Long vehiculoId;

    private Long choferId;

    private Long almacenId;

    private BigDecimal volumenT;

    private LocalDateTime horaLlegada;

    private LocalDateTime horaSalida;

    private Long estadoId;
}

