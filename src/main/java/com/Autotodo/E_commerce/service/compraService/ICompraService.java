package com.Autotodo.E_commerce.service.compraService;

import com.Autotodo.E_commerce.dto.compra.*;

public interface ICompraService {
    CompraRespuestaDTO getCompra(Integer id);
    CompraRespuestaDTO saveCompra(CompraRegistroDTO compra);
    void deleteCompra(Integer id);

    //Operaciones de detalle
    CompraDetalleRespuestaDTO saveCompraDetalle(CompraDetalleRegistroDTO detalle);
    CompraDetalleRespuestaDTO updateCompraDetalle(Integer id, CompraDetalleActualizacionDTO detalle);
    void deleteCompraDetalle(Integer id);
}
