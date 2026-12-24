package com.Autotodo.E_commerce.dto.venta;

import com.Autotodo.E_commerce.dto.medotoPago.MetodoPagoRegistroDTO;

import java.time.LocalDateTime;
import java.util.List;

public class VentaRegistroDTO {
    private LocalDateTime fecha;
    private MetodoPagoRegistroDTO metodoPago;
    private Integer usuario;
    private Integer cliente;
    private List<VentaDetalleRegistroDTO> ventaDetalleRegistroDTO;
}
