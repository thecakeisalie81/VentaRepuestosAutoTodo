package com.Autotodo.E_commerce.model.metodoPago;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;

@Entity
@Data
@Builder
public class MetodoPago {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Enumerated(EnumType.STRING)
    private MetodoDePago metodoDePago;
    private String descripcion;
    private String evidencia;
}
