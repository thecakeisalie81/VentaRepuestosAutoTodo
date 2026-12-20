package com.Autotodo.E_commerce.dto.venta;

import com.Autotodo.E_commerce.dto.medotoPago.MetodoPagoRegistroDTO;

import java.time.LocalDateTime;

public class VentaRegistroDTO {
    private LocalDateTime fecha;
    private Double subtotal;
    private Double impuesto;
    private MetodoPagoRegistroDTO metodoPago;
    private Integer usuario;
    private Integer cliente;
}
