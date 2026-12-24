package com.Autotodo.E_commerce.dto.compra;

import com.Autotodo.E_commerce.dto.producto.ProductoRespuestaDTO;

import java.math.BigDecimal;

public class CompraDetalleRespuestaDTO {
    private Integer idDetalleCompra;
    private Integer cantidad;
    private BigDecimal precioUnitario;
    private BigDecimal total;
    private ProductoRespuestaDTO producto;
}
