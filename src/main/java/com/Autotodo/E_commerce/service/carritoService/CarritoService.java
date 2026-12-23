package com.Autotodo.E_commerce.service.carritoService;

import com.Autotodo.E_commerce.dto.carrito.CarritoDetalleActualizacion;
import com.Autotodo.E_commerce.dto.carrito.CarritoDetalleRegistroDTO;
import com.Autotodo.E_commerce.dto.carrito.CarritoDetalleRespuestaDTO;
import com.Autotodo.E_commerce.dto.carrito.CarritoRespuestaDTO;
import com.Autotodo.E_commerce.repository.carritoRepository.ICarritoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CarritoService implements ICarritoService{

    private final ICarritoRepository carritoRepository;

    public void test() {
        System.out.println(carritoRepository);
    }


    @Override
    public CarritoRespuestaDTO getCarritoById(Integer id) {
        return null;
    }

    @Override
    public CarritoRespuestaDTO updateCarrito(Integer id) {
        return null;
    }

    @Override
    public CarritoDetalleRespuestaDTO getCarritoDetalleById(Integer id) {
        return null;
    }

    @Override
    public CarritoDetalleRespuestaDTO saveCarritoDetalle(CarritoDetalleRegistroDTO detalle) {
        return null;
    }

    @Override
    public CarritoDetalleRespuestaDTO updateCarritoDetalle(Integer id, CarritoDetalleActualizacion detalle) {
        return null;
    }

    @Override
    public void deleteCarritoDetalleById(Integer id) {

    }
}
