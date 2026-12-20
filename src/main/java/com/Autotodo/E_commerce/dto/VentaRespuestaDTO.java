package com.Autotodo.E_commerce.dto;


import java.time.LocalDateTime;
import java.util.List;

public class VentaRespuestaDTO {
    private Integer id;
    private LocalDateTime fecha;
    private Double subtotal;
    private Double impuesto;
    private MetodoPagoRespuesta metodoPago;
    private UsuarioRespuestaDTO usuario;
    private ClienteRespuestaDTO cliente;
    private List<VentaDetalleRespuestaDTO> listaDetalles;
}
