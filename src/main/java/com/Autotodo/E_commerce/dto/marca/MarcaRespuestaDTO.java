package com.Autotodo.E_commerce.dto.marca;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MarcaRespuestaDTO {
    private Integer id;
    private String nombre;
    private String descripcion;
}
