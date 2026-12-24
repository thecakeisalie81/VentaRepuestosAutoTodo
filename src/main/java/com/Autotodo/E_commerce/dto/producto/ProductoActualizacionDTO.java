package com.Autotodo.E_commerce.dto.producto;

import java.math.BigDecimal;
import java.util.List;

public class ProductoActualizacionDTO {
    private Integer id;
    private String codigo;
    private String nombre;
    private String descripcion;
    private BigDecimal precio;
    private Integer stock;
    private Integer stockMinimo;
    private Integer categoria;
    private Integer marca;
    private List<Integer> vehiculosCompatibles;
}
