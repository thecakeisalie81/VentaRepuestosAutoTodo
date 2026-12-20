package com.Autotodo.E_commerce.model.compra;

import com.Autotodo.E_commerce.model.producto.Proveedor;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@Builder
public class Compra {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idCompra;
    private LocalDateTime fecha;
    private Double subtotal;
    private Double impuesto;
    private Double total;

    @ManyToOne
    @JoinColumn(name = "idProveedor")
    private Proveedor proveedor;

    @OneToMany(mappedBy = "compra")
    private List<DetalleCompra> listaDetallesCompra;
}
