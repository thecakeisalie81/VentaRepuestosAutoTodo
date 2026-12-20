package com.Autotodo.E_commerce.dto.movimiento;

import com.Autotodo.E_commerce.model.movimiento.MovimientoEnum;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MovimientoRespuestaDTO {
    private Integer id;
    private MovimientoEnum tipoMovimiento;
    private String descripcion;
}
