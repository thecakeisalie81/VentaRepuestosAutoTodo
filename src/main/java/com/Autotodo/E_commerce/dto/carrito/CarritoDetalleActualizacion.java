package com.Autotodo.E_commerce.dto.carrito;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CarritoDetalleActualizacion {
    private Integer cantidad;
    private Integer productoId;
}
