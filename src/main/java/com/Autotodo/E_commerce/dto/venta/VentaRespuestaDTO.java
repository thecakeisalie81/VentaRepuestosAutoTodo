package com.Autotodo.E_commerce.dto.venta;


import com.Autotodo.E_commerce.dto.cliente.ClienteRespuestaDTO;
import com.Autotodo.E_commerce.dto.medotoPago.MetodoPagoRespuestaDTO;
import com.Autotodo.E_commerce.dto.usuario.UsuarioRespuestaDTO;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class VentaRespuestaDTO {
    private Integer id;
    private LocalDateTime fecha;
    private BigDecimal total;
    private MetodoPagoRespuestaDTO metodoPago;
    private UsuarioRespuestaDTO usuario;
    private ClienteRespuestaDTO cliente;
    private List<VentaDetalleRespuestaDTO> listaDetalles;
}
