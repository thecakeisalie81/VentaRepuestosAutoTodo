package com.Autotodo.E_commerce.model.movimiento;

import com.Autotodo.E_commerce.model.producto.Producto;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
@Builder
public class MovimientoInventario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idMovimiento;
    private MovimientoEnum tipoMovimiento;
    private String descripcion;
    private LocalDateTime fecha;

    @ManyToOne
    @JoinColumn(name = "producto", referencedColumnName = "idProducto")
    private Producto producto;
}
