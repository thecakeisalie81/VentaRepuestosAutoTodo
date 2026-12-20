package com.Autotodo.E_commerce.model.producto;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Builder
public class Vehiculo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idVehiculo;
    private String nombreVehiculo;
    private Integer anio;

    @ManyToMany(mappedBy = "vehiculosCompatibles")
    private List<Producto> repuestosCompatibles;
}
