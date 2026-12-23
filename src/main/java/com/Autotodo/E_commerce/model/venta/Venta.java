package com.Autotodo.E_commerce.model.venta;

import com.Autotodo.E_commerce.model.usuarios.Cliente;
import com.Autotodo.E_commerce.model.metodoPago.MetodoPago;
import com.Autotodo.E_commerce.model.usuarios.Usuario;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@Builder
public class Venta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idVenta;
    private LocalDateTime fecha;
    private MetodoPago metodoPago;

    @ManyToOne
    @JoinColumn(name = "idUsuario")
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "idCliente")
    private Cliente cliente;

    @OneToMany(mappedBy = "venta")
    private List<DetalleVenta> listaDetalles;

    public BigDecimal calcularTotal(){
        return listaDetalles.stream()
                .map(DetalleVenta::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
