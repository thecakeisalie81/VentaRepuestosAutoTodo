package com.Autotodo.E_commerce.service.ventaService;

import com.Autotodo.E_commerce.dto.venta.*;

public interface IVentaService {
    VentaRespuestaDTO getVenta(Integer id);
    VentaRespuestaDTO saveVenta(VentaRegistroDTO venta);
    void deleteVenta(Integer id);

    //Operaciones de detalles
    VentaDetalleRespuestaDTO saveVentaDetalle(VentaDetalleRegistroDTO venta);
    VentaDetalleRespuestaDTO updateVentaDetalle(Integer id, VentaDetalleActualizacionDTO venta);
    void deleteVentaDetalle(Integer id);
}
