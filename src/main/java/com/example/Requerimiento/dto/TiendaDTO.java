package com.example.Requerimiento.dto;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TiendaDTO {
    private Long id;
    private String ruc;
    private String razonSocial;
    private String telefono;
    private String vhInicio;
    private String vhFin;
    private String direccion;
    private Long estadoId;
}

