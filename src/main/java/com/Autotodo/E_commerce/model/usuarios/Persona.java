package com.Autotodo.E_commerce.model.usuarios;


import com.Autotodo.E_commerce.model.carrito.Carrito;
import jakarta.persistence.*;
import lombok.Data;

@Data
@MappedSuperclass
public class Persona {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nombre;
    private String cedula;
    private String telefono;
    private String correoElectronico;
    private String password;
    private String direccion;

    @OneToOne
    @JoinColumn(name = "idCarrito")
    private Carrito carrito;
}
