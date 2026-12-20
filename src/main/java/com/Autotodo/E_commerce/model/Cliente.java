package com.Autotodo.E_commerce.model;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Builder
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idCliente;
    private String nombre;
    private String cedula;
    private String telefono;
    private String correoElectronico;
    private String password;
    private String direccion;

    @OneToMany(mappedBy = "usuario")
    private List<Venta> listaVentas;

    @OneToOne
    @JoinColumn(name = "idCarrito")
    private Carrito carrito;
}
