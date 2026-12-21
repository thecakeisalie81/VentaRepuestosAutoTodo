package com.Autotodo.E_commerce.repository.metodoPagoRepository;

import com.Autotodo.E_commerce.model.metodoPago.MetodoPago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IMetodoPagoRepository extends JpaRepository<MetodoPago, Integer> {
}
