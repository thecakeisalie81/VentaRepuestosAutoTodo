package com.Autotodo.E_commerce.model;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Builder
public class Proveedor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idProveedor;
    private String nombre;
    private String telefono;
    private String correoElectronico;
    private String direccion;

    @OneToMany(mappedBy = "proveedor")
    private List<Producto> listaProductos;
}
