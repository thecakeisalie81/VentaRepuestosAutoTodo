package com.Autotodo.E_commerce.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class ProveedorRespuestaDTO {
    private Integer idProveedor;
    private String nombre;
    private String telefono;
    private String correoElectronico;
    private String direccion;
}
