package com.Autotodo.E_commerce.repository;

import com.Autotodo.E_commerce.model.movimiento.MovimientoInventario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IMovimientoRepository extends JpaRepository<MovimientoInventario, Integer> {
}
