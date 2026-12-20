package com.Autotodo.E_commerce.dto.marca;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MarcaRegistroDTO {
    private String nombre;
    private String descripcion;
}
