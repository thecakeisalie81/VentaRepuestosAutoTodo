package com.Autotodo.E_commerce.repository;

import com.Autotodo.E_commerce.model.producto.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IProductoRepository extends JpaRepository<Producto, Integer> {
}
