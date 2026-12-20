package com.Autotodo.E_commerce.dto.compra;

import com.Autotodo.E_commerce.dto.proveedor.ProveedorRespuestaDTO;

import java.time.LocalDateTime;
import java.util.List;

public class CompraRespuestaDTO {
    private Integer id;
    private LocalDateTime fecha;
    private Double subtotal;
    private Double impuesto;
    private Double total;
    private ProveedorRespuestaDTO proveedor;
    private List<CompraDetalleRespuestaDTO> listaDetalles;
}
