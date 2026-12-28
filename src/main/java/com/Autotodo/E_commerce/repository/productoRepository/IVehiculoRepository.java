package com.Autotodo.E_commerce.repository.productoRepository;

import com.Autotodo.E_commerce.model.producto.Vehiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IVehiculoRepository extends JpaRepository<Vehiculo, Integer> {
    @Query("""
    SELECT v FROM Vehiculo v
    WHERE (v.nombreVehiculo IS NULL OR v.nombreVehiculo = :nombre)
    AND (v.anio IS NULL OR v.anio = :anio)
    """)
    List<Vehiculo> findByNombreAndAnio(@Param("nombre") String nombre, @Param("anio")  Integer anio);
}
