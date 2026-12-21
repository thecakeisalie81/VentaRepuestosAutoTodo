package com.Autotodo.E_commerce.repository.productoRepository;

import com.Autotodo.E_commerce.model.producto.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IProductoRepository extends JpaRepository<Producto, Integer> {
}
