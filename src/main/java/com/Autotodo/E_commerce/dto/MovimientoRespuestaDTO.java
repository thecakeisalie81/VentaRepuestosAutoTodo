package com.Autotodo.E_commerce.dto;

import com.Autotodo.E_commerce.model.MovimientoEnum;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MovimientoRespuestaDTO {
    private Integer id;
    private MovimientoEnum tipoMovimiento;
    private String descripcion;
}
