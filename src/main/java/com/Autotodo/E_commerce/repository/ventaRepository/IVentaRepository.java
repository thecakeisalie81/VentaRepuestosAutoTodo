package com.Autotodo.E_commerce.repository.ventaRepository;

import com.Autotodo.E_commerce.model.venta.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IVentaRepository extends JpaRepository<Venta, Integer> {
}
