package com.example.Requerimiento.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.math.BigDecimal;
import java.time.LocalDateTime;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@Table(name="SERVICIO_VEHICULO")
public class Serviciovehiculo {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "SERVICIO_ID", nullable = false)
    private Servicio servicio;

    @ManyToOne
    @JoinColumn(name = "VEHICULO_ID", nullable = false)
    private Vehiculo vehiculo;

    @ManyToOne
    @JoinColumn(name = "CHOFER_ID", nullable = false)
    private Chofer chofer;

    @ManyToOne
    @JoinColumn(name = "ALMACEN_ID", nullable = false)
    private Almacen almacen;

    @Column(name = "VOLUMEN_T", precision = 10, scale = 2)
    private BigDecimal volumenT;

    @Column(name = "HORA_LLEGADA")
    private LocalDateTime horaLlegada;

    @Column(name = "HORA_SALIDA")
    private LocalDateTime horaSalida;

    @ManyToOne
    @JoinColumn(name = "ESTADO_ID", nullable = false)
    private Estado estado;

    @OneToMany(mappedBy = "servicioVehiculo", fetch = FetchType.LAZY)
    private List<Detalle> detalles;
}
