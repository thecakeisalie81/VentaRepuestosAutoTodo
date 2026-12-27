package com.Autotodo.E_commerce.service.vehiculoService;

import com.Autotodo.E_commerce.dto.vehiculo.VehiculoRegistroDTO;
import com.Autotodo.E_commerce.dto.vehiculo.VehiculoRespuestaDTO;
import com.Autotodo.E_commerce.exception.ResourceNotFoundException;
import com.Autotodo.E_commerce.mapper.Mapper;
import com.Autotodo.E_commerce.model.producto.Vehiculo;
import com.Autotodo.E_commerce.repository.productoRepository.IVehiculoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@AllArgsConstructor
public class VehiculoService implements IVehiculoService{

    private final IVehiculoRepository vehiculoRepository;

    @Override
    public VehiculoRespuestaDTO getVehiculo(Integer id) {
        return vehiculoRepository.findById(id).map(Mapper::toDTO).orElseThrow(
                () -> new ResourceNotFoundException("Vehiculo no encontrado con el id "+id)
        );
    }

    @Override
    public VehiculoRespuestaDTO saveVehiculo(VehiculoRegistroDTO vehiculoDTO) {

        Vehiculo vehiculo = Vehiculo.builder()
                .anio(vehiculoDTO.getAnio())
                .nombreVehiculo(vehiculoDTO.getNombre())
                .build();

        return Mapper.toDTO(vehiculoRepository.save(vehiculo));
    }

    @Override
    public VehiculoRespuestaDTO updateVehiculo(Integer id, VehiculoRegistroDTO vehiculoDTO) {

        Vehiculo vehiculo = vehiculoRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Vehiculo no encontrado con el id "+id)
        );

        vehiculo.setAnio(vehiculoDTO.getAnio());
        vehiculo.setNombreVehiculo(vehiculoDTO.getNombre());

        return Mapper.toDTO(vehiculoRepository.save(vehiculo));
    }

    @Override
    public void deleteVehiculo(Integer id) {
        if (vehiculoRepository.findById(id).isPresent()) {
            vehiculoRepository.deleteById(id);
        }else {
            throw new ResourceNotFoundException("Vehiculo no encontrado con el id "+id);
        }
    }

    @Override
    public List<VehiculoRespuestaDTO> getAllVehiculos(String nombre, Integer anio) {
        if (nombre == null || anio == null) {
            return vehiculoRepository.findAll().stream()
                    .map(Mapper::toDTO).toList();
        }

        return vehiculoRepository.findByNombreAndAnio(nombre, anio).stream()
                .map(Mapper::toDTO).toList();
    }
}
