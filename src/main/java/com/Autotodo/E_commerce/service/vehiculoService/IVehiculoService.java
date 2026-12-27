package com.Autotodo.E_commerce.service.vehiculoService;

import com.Autotodo.E_commerce.dto.vehiculo.VehiculoRegistroDTO;
import com.Autotodo.E_commerce.dto.vehiculo.VehiculoRespuestaDTO;
import org.hibernate.query.Page;

import java.util.List;

public interface IVehiculoService {
    VehiculoRespuestaDTO getVehiculo(Integer id);
    VehiculoRespuestaDTO saveVehiculo(VehiculoRegistroDTO vehicula);
    VehiculoRespuestaDTO updateVehiculo(Integer id, VehiculoRegistroDTO vehiculo);
    void deleteVehiculo(Integer id);

    List<VehiculoRespuestaDTO> getAllVehiculos(String nombre, Integer anio);
}
