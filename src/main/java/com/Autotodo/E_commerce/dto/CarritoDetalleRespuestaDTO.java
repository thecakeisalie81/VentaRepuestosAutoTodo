package com.Autotodo.E_commerce.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CarritoDetalleRespuestaDTO {
    private Integer id;
    private Double subtotal;
    private Integer cantidad;
    private ProductoRespuestaDTO producto;
}
