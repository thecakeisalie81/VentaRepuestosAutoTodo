package com.Autotodo.E_commerce.model.producto;

import com.Autotodo.E_commerce.model.usuarios.Persona;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Entity
@Data
@Builder
public class Proveedor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idProveedor;
    private String nombre;
    private String cedula;
    private String telefono;
    private String correoElectronico;

    @OneToMany(mappedBy = "proveedor")
    private List<Producto> listaProductos;
}
