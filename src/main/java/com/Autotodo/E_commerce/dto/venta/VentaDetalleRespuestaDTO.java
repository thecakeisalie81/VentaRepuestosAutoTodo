package com.Autotodo.E_commerce.dto.venta;

import com.Autotodo.E_commerce.dto.producto.ProductoRespuestaDTO;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class VentaDetalleRespuestaDTO {
    private Integer id;
    private Integer cantidad;
    private BigDecimal precioUnitario;
    private BigDecimal subtotal;
    private ProductoRespuestaDTO producto;
}
