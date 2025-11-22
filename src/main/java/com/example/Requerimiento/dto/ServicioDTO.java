package com.example.Requerimiento.dto;

import lombok.*;

import java.util.Date;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ServicioDTO {
    private Long id;
    private String codigo;
    private Long estadoId;
    private Date fecha;
}

