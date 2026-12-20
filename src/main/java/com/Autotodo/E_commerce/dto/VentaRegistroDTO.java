package com.Autotodo.E_commerce.dto;

import java.time.LocalDateTime;

public class VentaRegistroDTO {
    private LocalDateTime fecha;
    private Double subtotal;
    private Double impuesto;
    private MetodoPagoRegistroDTO metodoPago;
    private Integer usuario;
    private Integer cliente;
}
