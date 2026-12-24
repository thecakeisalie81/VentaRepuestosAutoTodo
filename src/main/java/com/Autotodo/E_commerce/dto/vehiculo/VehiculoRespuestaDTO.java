package com.Autotodo.E_commerce.dto.vehiculo;

import com.Autotodo.E_commerce.dto.producto.ProductoRespuestaDTO;

import java.util.List;

public class VehiculoRespuestaDTO {
    private Integer idVehiculo;
    private String nombreVehiculo;
    private Integer anio;
    private List<ProductoRespuestaDTO> repuestosCompatibles;
}
