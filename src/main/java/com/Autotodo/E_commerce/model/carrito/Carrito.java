package com.Autotodo.E_commerce.model.carrito;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Data
@Builder
public class Carrito {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idCarrito;

    @OneToMany(mappedBy = "carrito")
    private List<CarritoDetalle> listaCarrito;

    public BigDecimal calcularSubtotal() {
        return listaCarrito.stream()
                .map(CarritoDetalle::calcularSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
