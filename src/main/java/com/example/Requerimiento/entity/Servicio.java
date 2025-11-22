package com.example.Requerimiento.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@Table(name="SERVICIO")
public class Servicio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "CODIGO", unique = true, nullable = false, length = 5)
    private String codigo;

    @ManyToOne
    @JoinColumn(name = "ESTADO_ID", nullable = false)
    private Estado estado;

    @Column(name = "FECHA", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date fecha;

    @OneToMany(mappedBy = "servicio", fetch = FetchType.LAZY)
    private List<Serviciovehiculo> servicioVehiculos;



}
