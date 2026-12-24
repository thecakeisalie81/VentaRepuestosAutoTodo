package com.Autotodo.E_commerce.dto.compra;

import java.time.LocalDateTime;
import java.util.List;

public class CompraRegistroDTO {
    private LocalDateTime fecha;
    private Double total;
    private Integer proveedor;
    private List<CompraDetalleRegistroDTO> compraDetalleRegistroDTOList;
}
