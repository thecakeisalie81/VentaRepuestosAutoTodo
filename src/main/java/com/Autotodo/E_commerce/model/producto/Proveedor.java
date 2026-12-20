package com.Autotodo.E_commerce.model.producto;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Entity
@Data
@Builder
@EqualsAndHashCode(callSuper = true)
public class Proveedor {

    @OneToMany(mappedBy = "proveedor")
    private List<Producto> listaProductos;
}
