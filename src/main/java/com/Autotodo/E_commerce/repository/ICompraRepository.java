package com.Autotodo.E_commerce.repository;

import com.Autotodo.E_commerce.model.compra.Compra;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ICompraRepository extends JpaRepository<Compra, Integer> {
}
