package com.example.Barberia.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "servicios")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Servicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "servicio_id")
    private Integer servicioId;

    @Column(name = "nombre_servicio")
    private String nombreServicio;

    private String descripcion;

    private BigDecimal precio;

    @Column(name = "duracion_minutos")
    private Integer duracionMinutos;

    private Boolean estado;

}
