package com.Autotodo.E_commerce.repository.compraRepository;

import com.Autotodo.E_commerce.model.compra.Compra;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ICompraRepository extends JpaRepository<Compra, Integer> {
}
