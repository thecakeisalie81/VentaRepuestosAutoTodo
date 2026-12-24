package com.Autotodo.E_commerce.dto.movimiento;

import com.Autotodo.E_commerce.model.movimiento.MovimientoEnum;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MovimientoRegistroDTO {
    private MovimientoEnum tipoMovimiento;
    private String descripcion;
    private Integer productoId;
}
