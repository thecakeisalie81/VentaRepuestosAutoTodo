package com.Autotodo.E_commerce.model.compra;

import com.Autotodo.E_commerce.model.producto.Producto;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Data
@Builder
public class DetalleCompra {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idDetalleCompra;
    private Integer cantidad;
    private BigDecimal precioUnitario;

    @ManyToOne
    @JoinColumn(name = "idProducto")
    private Producto producto;

    @ManyToOne
    @JoinColumn(name = "idCompra")
    private Compra compra;

    public BigDecimal calcularSubtotal(){
        return precioUnitario.multiply(BigDecimal.valueOf(cantidad));
    }
}
