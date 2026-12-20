package com.Autotodo.E_commerce.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class CarritoRespuestaDTO {
    private Integer id;
    private List<CarritoDetalleRespuestaDTO> listaDetalles;
}
