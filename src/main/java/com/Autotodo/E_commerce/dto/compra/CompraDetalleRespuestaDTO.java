package com.Autotodo.E_commerce.dto.compra;

import com.Autotodo.E_commerce.dto.producto.ProductoRespuestaDTO;

public class CompraDetalleRespuestaDTO {
    private Integer idDetalleCompra;
    private Integer cantidad;
    private Double precioUnitario;
    private Double subtotal;
    private ProductoRespuestaDTO producto;
}
