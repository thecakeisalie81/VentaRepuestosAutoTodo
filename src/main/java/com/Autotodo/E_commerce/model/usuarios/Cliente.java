package com.Autotodo.E_commerce.model.usuarios;

import com.Autotodo.E_commerce.model.carrito.Carrito;
import com.Autotodo.E_commerce.model.venta.Venta;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Entity
@Data
@Builder
@EqualsAndHashCode(callSuper = true)
public class Cliente extends Persona{

    @OneToMany(mappedBy = "usuario")
    private List<Venta> listaVentas;

    @OneToOne
    @JoinColumn(name = "idCarrito")
    private Carrito carrito;
}
