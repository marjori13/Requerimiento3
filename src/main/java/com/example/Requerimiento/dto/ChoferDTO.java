package com.example.Requerimiento.dto;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChoferDTO {
    private Long id;
    private String nombres;
    private String apellidos;
    private String numLicencia;
    private String dni;
    private Long estadoId;
    private Long usuarioId; /*falta crear lo que es usuario, en otra clase borre usuario solo en chofer no*/
}

