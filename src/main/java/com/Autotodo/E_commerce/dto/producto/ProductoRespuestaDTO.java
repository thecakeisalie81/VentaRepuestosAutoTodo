package com.Autotodo.E_commerce.dto.producto;

import com.Autotodo.E_commerce.dto.categoria.CategoriaRespuestaDTO;
import com.Autotodo.E_commerce.dto.marca.MarcaRespuestaDTO;
import com.Autotodo.E_commerce.dto.vehiculo.VehiculoRespuestaDTO;
import com.Autotodo.E_commerce.dto.vehiculo.VehiculoResumenDTO;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
public class ProductoRespuestaDTO {
    private Integer id;
    private String codigo;
    private String nombre;
    private String descripcion;
    private BigDecimal precio;
    private Integer stock;
    private Integer stockMinimo;
    private String categoria;
    private String marca;
    private List<VehiculoResumenDTO> vehiculos;
}
