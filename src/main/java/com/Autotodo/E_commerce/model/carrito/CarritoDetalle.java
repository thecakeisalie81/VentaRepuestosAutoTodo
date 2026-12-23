package com.Autotodo.E_commerce.model.carrito;

import com.Autotodo.E_commerce.model.producto.Producto;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Data
@Builder
public class CarritoDetalle {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Integer idCarritoDetalle;
    private Integer cantidad;

    @ManyToOne
    @JoinColumn(name = "idProducto")
    private Producto producto;

    @ManyToOne
    @JoinColumn(name = "idCarrito")
    private Carrito carrito;

    public BigDecimal calcularSubtotal() {
        return producto.getPrecio().multiply(BigDecimal.valueOf(cantidad));
    }
}
