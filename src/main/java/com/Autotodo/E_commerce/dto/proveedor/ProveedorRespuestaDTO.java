package com.Autotodo.E_commerce.dto.proveedor;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ProveedorRespuestaDTO {
    private Integer idProveedor;
    private String nombre;
    private String telefono;
    private String correoElectronico;
    private String direccion;
}
