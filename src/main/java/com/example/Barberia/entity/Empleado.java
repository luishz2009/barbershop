package com.example.Barberia.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "empleados")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Empleado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "empleado_id")
    private Integer empleadoId;

    private String nombres;

    private String apellidos;

    private String telefono;

    private String correo;

    private String cargo;

    @Column(name = "porcentaje_comision")
    private BigDecimal porcentajeComision;

    private Boolean estado;
}
