package com.example.Requerimiento.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@Table(name="DOCUMENTO_DETALLE")
public class Documentodetalle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "TIPO_DOCUMENTO_ID", nullable = false)
    private Tipodocumento tipoDocumento;

    @Column(name = "OBSERVACION", length = 100)
    private String observacion;

    @ManyToOne
    @JoinColumn(name = "DETALLE_ID", nullable = false)
    private Detalle detalle;

    @Column(name = "URL_1", length = 500)
    private String url1;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "FECHA_1")
    private Date fecha1;

    @Column(name = "URL_2", length = 500)
    private String url2;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "FECHA_2")
    private Date fecha2;

    @ManyToOne
    @JoinColumn(name = "ESTADO_ID")
    private Estado estado;


}
