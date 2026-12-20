package com.Autotodo.E_commerce.model.carrito;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Builder
public class Carrito {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idCarrito;
    private Double subtotal;

    @OneToMany(mappedBy = "carrito")
    private List<CarritoDetalle> listaCarrito;
}
