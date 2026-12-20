package com.Autotodo.E_commerce.dto;

import com.Autotodo.E_commerce.model.Vehiculo;

import java.util.List;

public class ProductoRegistroDTO {
    private String codigo;
    private String nombre;
    private String descripcion;
    private Double precio;
    private Integer stock;
    private Integer stockMinimo;
    private Integer categoria;
    private Integer marca;
    private List<Integer> vehiculosCompatibles;
}
