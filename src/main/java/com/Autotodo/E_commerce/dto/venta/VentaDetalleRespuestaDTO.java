package com.Autotodo.E_commerce.dto.venta;

import com.Autotodo.E_commerce.dto.producto.ProductoRespuestaDTO;

public class VentaDetalleRespuestaDTO {
    private Integer id;
    private Integer cantidad;
    private Double precioUnitario;
    private Double subtotal;
    private ProductoRespuestaDTO producto;
}
