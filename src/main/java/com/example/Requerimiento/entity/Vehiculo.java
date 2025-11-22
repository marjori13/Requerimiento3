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
@Table(name="VEHICULO")
public class Vehiculo {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "PLACA", nullable = false, length = 7)
    private String placa;

    @Column(name = "MODELO", nullable = false, length = 50)
    private String modelo;

    @Column(name = "CAPACIDAD", precision = 10, scale = 2)
    private BigDecimal capacidad;

    @Column(name = "PRECIO", precision = 10, scale = 2)
    private BigDecimal  precio;

    @Column(name = "ALTURA", nullable = false)
    private Integer altura;

    @ManyToOne
    @JoinColumn(name = "ESTADO_ID", nullable = false)
    private Estado estado;


    @OneToMany(mappedBy = "vehiculo", fetch = FetchType.LAZY)
    private List<Serviciovehiculo> servicioVehiculos;

}
