package com.Autotodo.E_commerce.dto.vehiculo;

import com.Autotodo.E_commerce.dto.producto.ProductoRespuestaDTO;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class VehiculoRespuestaDTO {
    private Integer idVehiculo;
    private String nombreVehiculo;
    private Integer anio;
    private List<ProductoRespuestaDTO> repuestosCompatibles;
}
