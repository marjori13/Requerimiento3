package com.example.Requerimiento.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;


@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@Table(name="DETALLE")
public class Detalle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "TIENDA_ID", nullable = false)
    private Tienda tienda;

    @Column(name = "VOLUMEN",precision = 10, scale = 2)
    private BigDecimal volumen;

    @ManyToOne
    @JoinColumn(name = "SERVICIO_VEHICULO_ID", nullable = false)
    private Serviciovehiculo servicioVehiculo;

    @ManyToOne
    @JoinColumn(name = "ESTADO_ID", nullable = false)
    private Estado estado;

    @OneToMany(mappedBy = "detalle", fetch = FetchType.LAZY)
    private List<Documentodetalle> documentoDetalles;
}

