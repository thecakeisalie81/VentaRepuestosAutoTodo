package com.Autotodo.E_commerce.service.carritoService;

import com.Autotodo.E_commerce.dto.carrito.CarritoDetalleActualizacion;
import com.Autotodo.E_commerce.dto.carrito.CarritoDetalleRegistroDTO;
import com.Autotodo.E_commerce.dto.carrito.CarritoDetalleRespuestaDTO;
import com.Autotodo.E_commerce.dto.carrito.CarritoRespuestaDTO;

public interface ICarritoService {
    CarritoRespuestaDTO getCarritoById(Integer id);
    CarritoRespuestaDTO updateCarrito(Integer id);

    //Operaciones de detalle
    CarritoDetalleRespuestaDTO getCarritoDetalleById(Integer id);
    CarritoDetalleRespuestaDTO saveCarritoDetalle(CarritoDetalleRegistroDTO detalle);
    CarritoDetalleRespuestaDTO updateCarritoDetalle(Integer id, CarritoDetalleActualizacion detalle);
    void deleteCarritoDetalleById(Integer id);
}
