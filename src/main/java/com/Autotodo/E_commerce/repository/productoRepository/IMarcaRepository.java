package com.Autotodo.E_commerce.repository.productoRepository;

import com.Autotodo.E_commerce.model.producto.Marca;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IMarcaRepository extends JpaRepository<Marca, Integer> {
}
