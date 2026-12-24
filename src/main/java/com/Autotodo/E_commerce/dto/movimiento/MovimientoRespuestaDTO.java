package com.Autotodo.E_commerce.dto.movimiento;

import com.Autotodo.E_commerce.dto.producto.ProductoRespuestaDTO;
import com.Autotodo.E_commerce.model.movimiento.MovimientoEnum;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class MovimientoRespuestaDTO {
    private Integer id;
    private MovimientoEnum tipoMovimiento;
    private String descripcion;
    private LocalDateTime fecha;
    private ProductoRespuestaDTO producto;
}
