package com.example.Requerimiento.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@Table(name="ESTADO")
public class Estado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "ESTADO", nullable = false, length = 50)
    private String estado;

    @OneToMany(mappedBy = "estado", fetch = FetchType.LAZY)
    private List<Chofer> choferes;

    @OneToMany(mappedBy = "estado", fetch = FetchType.LAZY)
    private List<Detalle> detalles;

    @OneToMany(mappedBy = "estado", fetch = FetchType.LAZY)
    private List<Documentodetalle> documentosDetalle;

    @OneToMany(mappedBy = "estado", fetch = FetchType.LAZY)
    private List<Serviciovehiculo> servicioVehiculos;

    @OneToMany(mappedBy = "estado", fetch = FetchType.LAZY)
    private List<Tienda> tiendas;

    @OneToMany(mappedBy = "estado", fetch = FetchType.LAZY)
    private List<Vehiculo> vehiculos;
}

