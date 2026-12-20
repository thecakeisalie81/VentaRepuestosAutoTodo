package com.Autotodo.E_commerce.model.producto;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Builder
public class Marca {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idMarca;
    private String nombre;
    private String descripcion;

    @OneToMany(mappedBy = "marca")
    private List<Producto> listaProductos;
}
