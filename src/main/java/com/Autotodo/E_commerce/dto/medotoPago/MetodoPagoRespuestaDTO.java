package com.Autotodo.E_commerce.dto.medotoPago;

import com.Autotodo.E_commerce.model.metodoPago.MetodoPago;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MetodoPagoRespuestaDTO {
    private Integer id;
    private MetodoPago metodoPago;
    private String descripcion;
    private String evidencia;
}
