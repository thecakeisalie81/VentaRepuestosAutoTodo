package com.Autotodo.E_commerce.dto.compra;

import com.Autotodo.E_commerce.dto.proveedor.ProveedorRespuestaDTO;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class CompraRespuestaDTO {
    private Integer id;
    private LocalDateTime fecha;
    private BigDecimal total;
    private ProveedorRespuestaDTO proveedor;
    private List<CompraDetalleRespuestaDTO> listaDetalles;
}
