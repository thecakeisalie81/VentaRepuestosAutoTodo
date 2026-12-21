package com.Autotodo.E_commerce.repository.movimientoRepository;

import com.Autotodo.E_commerce.model.movimiento.MovimientoInventario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IMovimientoRepository extends JpaRepository<MovimientoInventario, Integer> {
}
