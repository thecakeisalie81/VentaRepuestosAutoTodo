package com.Autotodo.E_commerce.model.compra;

import com.Autotodo.E_commerce.model.producto.Proveedor;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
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

    @ManyToOne
    @JoinColumn(name = "idProveedor")
    private Proveedor proveedor;

    @OneToMany(mappedBy = "compra")
    private List<DetalleCompra> listaDetallesCompra;

    public BigDecimal getTotal() {
        return listaDetallesCompra.stream()
                .map(DetalleCompra::calcularSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
