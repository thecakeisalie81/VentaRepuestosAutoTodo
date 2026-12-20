package com.Autotodo.E_commerce.dto.categoria;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CategoriaRegistroDTO {
    private String nombre;
    private String descripcion;
}
