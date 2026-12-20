package com.Autotodo.E_commerce.repository;

import com.Autotodo.E_commerce.model.venta.Venta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IVentaRepository extends JpaRepository<Venta, Integer> {
}
