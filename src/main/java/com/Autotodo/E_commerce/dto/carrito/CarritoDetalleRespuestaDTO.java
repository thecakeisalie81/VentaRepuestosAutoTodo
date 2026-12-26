package com.Autotodo.E_commerce.dto.carrito;

import com.Autotodo.E_commerce.dto.producto.ProductoRespuestaDTO;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class CarritoDetalleRespuestaDTO {
    private Integer id;
    private BigDecimal subtotal;
    private Integer cantidad;
    private ProductoRespuestaDTO producto;
}
