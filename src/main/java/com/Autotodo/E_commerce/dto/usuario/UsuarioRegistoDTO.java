package com.Autotodo.E_commerce.dto.usuario;

import com.Autotodo.E_commerce.model.usuarios.Permisos;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UsuarioRegistoDTO {
    private String nombre;
    private String cedula;
    private String telefono;
    private String correoElectronico;
    private String password;
    private String direccion;
    private Permisos tipoEmpleado;
}
