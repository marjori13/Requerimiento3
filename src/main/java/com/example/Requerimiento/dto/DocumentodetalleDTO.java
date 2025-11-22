package com.example.Requerimiento.dto;

import lombok.*;

import java.util.Date;



@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DocumentodetalleDTO {
    private Long id;
    private Long tipoDocumentoId;
    private String observacion;
    private Long detalleId;
    private String url1;
    private Date fecha1;
    private String url2;
    private Date fecha2;
    private Long estadoId;
}

