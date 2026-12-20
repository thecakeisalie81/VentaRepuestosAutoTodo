package com.Autotodo.E_commerce.dto.carrito;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CarritoDetalleRegistroDTO {
    private Double subtotal;
    private Integer cantidad;
    private Integer carritoId;
    private Integer productoId;
}
