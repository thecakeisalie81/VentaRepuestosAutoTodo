package com.Autotodo.E_commerce.model.usuarios;

import jakarta.persistence.Entity;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Data
@Builder
@EqualsAndHashCode(callSuper = true)
public class Usuario extends Persona{
    private Permisos tipoEmpleado;
}
