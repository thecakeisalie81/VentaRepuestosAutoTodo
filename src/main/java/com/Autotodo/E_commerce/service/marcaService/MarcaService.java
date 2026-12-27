package com.Autotodo.E_commerce.service.marcaService;

import com.Autotodo.E_commerce.dto.marca.MarcaActualizacionDTO;
import com.Autotodo.E_commerce.dto.marca.MarcaRegistroDTO;
import com.Autotodo.E_commerce.dto.marca.MarcaRespuestaDTO;
import com.Autotodo.E_commerce.exception.ResourceNotFoundException;
import com.Autotodo.E_commerce.mapper.Mapper;
import com.Autotodo.E_commerce.model.producto.Marca;
import com.Autotodo.E_commerce.repository.productoRepository.IMarcaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class MarcaService implements IMarcaService {

    private final IMarcaRepository marcaRepository;

    @Override
    public List<MarcaRespuestaDTO> getMarcas() {
        return marcaRepository.findAll().stream().map(
                Mapper::toDTO
        ).toList();
    }

    @Override
    public MarcaRespuestaDTO getMarca(Integer id) {
        return Mapper.toDTO(marcaRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Marca no encontrada con id "+id)
        ));
    }

    @Override
    public MarcaRespuestaDTO saveMarca(MarcaRegistroDTO marcaDTO) {
        Marca marca = Marca.builder()
                .nombre(marcaDTO.getNombre())
                .build();
        return Mapper.toDTO(marcaRepository.save(marca));
    }

    @Override
    public MarcaRespuestaDTO updateMarca(Integer id, MarcaActualizacionDTO marcaDTO) {

        Marca marca = marcaRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Marca no encontrada con id "+id)
        );

        marca.setNombre(marcaDTO.getNombre());

        return Mapper.toDTO(marcaRepository.save(marca));
    }

    @Override
    public void deleteMarca(Integer id) {
        if (marcaRepository.findById(id).isPresent()) {
            marcaRepository.deleteById(id);
        }else {
            throw new ResourceNotFoundException("Marca no encontrada con id "+id);
        }
    }
}
