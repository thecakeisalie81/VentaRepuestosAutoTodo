package com.Autotodo.E_commerce.model.carrito;

import com.Autotodo.E_commerce.model.producto.Producto;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;

@Entity
@Data
@Builder
public class CarritoDetalle {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Integer idCarritoDetalle;
    private Double subtotal;
    private Integer cantidad;

    @ManyToOne
    @JoinColumn(name = "idCarrito")
    private Carrito carrito;

    @ManyToOne
    @JoinColumn(name = "idProducto")
    private Producto producto;
}
