package com.Autotodo.E_commerce.dto.cliente;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ClienteRespuestaDTO {
    private Integer id;
    private String nombre;
    private String cedula;
    private String telefono;
    private String correoElectronico;
    private String direccion;
}
