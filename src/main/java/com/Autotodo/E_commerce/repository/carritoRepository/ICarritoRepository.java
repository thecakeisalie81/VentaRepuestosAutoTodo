package com.Autotodo.E_commerce.repository.carritoRepository;

import com.Autotodo.E_commerce.model.carrito.Carrito;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ICarritoRepository extends JpaRepository<Carrito, Integer> {
}
