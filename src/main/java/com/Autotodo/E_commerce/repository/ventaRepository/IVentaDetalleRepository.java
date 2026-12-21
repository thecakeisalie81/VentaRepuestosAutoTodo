package com.Autotodo.E_commerce.repository.ventaRepository;

import com.Autotodo.E_commerce.model.venta.DetalleVenta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IVentaDetalleRepository extends JpaRepository<DetalleVenta, Integer> {
}
