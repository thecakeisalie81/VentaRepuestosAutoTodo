package com.Autotodo.E_commerce.repository.carritoRepository;

import com.Autotodo.E_commerce.model.carrito.CarritoDetalle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ICarritoDetalleRepository extends JpaRepository<CarritoDetalle, Integer> {
}
