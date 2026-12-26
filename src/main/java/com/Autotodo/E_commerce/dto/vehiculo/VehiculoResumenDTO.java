package com.Autotodo.E_commerce.dto.vehiculo;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class VehiculoResumenDTO {
    private Integer idVehiculo;
    private String nombreVehiculo;
    private Integer anio;
}
