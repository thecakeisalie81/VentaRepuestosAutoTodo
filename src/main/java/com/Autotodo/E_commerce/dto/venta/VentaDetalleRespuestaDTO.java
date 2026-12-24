package com.Autotodo.E_commerce.dto.venta;

import com.Autotodo.E_commerce.dto.producto.ProductoRespuestaDTO;

import java.math.BigDecimal;

public class VentaDetalleRespuestaDTO {
    private Integer id;
    private Integer cantidad;
    private BigDecimal precioUnitario;
    private BigDecimal subtotal;
    private ProductoRespuestaDTO producto;
}
