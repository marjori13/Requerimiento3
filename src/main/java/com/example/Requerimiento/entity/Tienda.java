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
@Table(name="TIENDA")
public class Tienda {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "RUC", nullable = false, length = 15)
    private String ruc;

    @Column(name = "RAZON_SOCIAL", nullable = false, length = 50)
    private String razonSocial;

    @Column(name = "TELEFONO", nullable = false, length = 15)
    private String telefono;

    @Column(name = "VH_INICIO", nullable = false, length = 10)
    private String vhInicio;

    @Column(name = "VH_FIN", nullable = false, length = 10)
    private String vhFin;

    @Column(name = "DIRECCION", nullable = false, length = 150)
    private String direccion;

    @ManyToOne
    @JoinColumn(name = "ESTADO_ID", nullable = false)
    private Estado estado;

    @OneToMany(mappedBy = "tienda", fetch = FetchType.LAZY)
    private List<Detalle> detalles;
}
