package com.Autotodo.E_commerce.dto;

import com.Autotodo.E_commerce.model.MetodoPago;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MetodoPagoRegistroDTO {
    private MetodoPago metodoPago;
    private String descripcion;
    private String evidencia;
}
