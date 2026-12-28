package com.Autotodo.E_commerce.service.metodoPagoService;

import com.Autotodo.E_commerce.dto.medotoPago.MetodoPagoRegistroDTO;
import com.Autotodo.E_commerce.dto.medotoPago.MetodoPagoRespuestaDTO;
import com.Autotodo.E_commerce.exception.ResourceNotFoundException;
import com.Autotodo.E_commerce.mapper.Mapper;
import com.Autotodo.E_commerce.model.metodoPago.MetodoPago;
import com.Autotodo.E_commerce.repository.metodoPagoRepository.IMetodoPagoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class MetodoPagoService implements IMetodoDePagoService{

    private final IMetodoPagoRepository metodoPagoRepository;

    @Override
    public MetodoPagoRespuestaDTO getMetodoDePago(Integer id) {
        return metodoPagoRepository.findById(id).map(Mapper::toDTO).orElseThrow(
                () -> new ResourceNotFoundException("Evidencia de pago no encontrada con el id "+id)
        );
    }

    @Override
    public MetodoPagoRespuestaDTO saveMetodoDePago(MetodoPagoRegistroDTO evidenciaPago) {

        MetodoPago evidencia = MetodoPago.builder()
                .descripcion(evidenciaPago.getDescripcion())
                .metodoDePago(evidenciaPago.getMetodoPago())
                .metodoDePago(evidenciaPago.getMetodoPago())
                .build();

        return Mapper.toDTO(metodoPagoRepository.save(evidencia));
    }

    @Override
    public MetodoPagoRespuestaDTO updateMetodoDePago(Integer id, MetodoPagoRegistroDTO evidenciaPago) {
        MetodoPago evidencia = metodoPagoRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Evidencia de pago no encontrada con el id "+id)
        );

        evidencia.setDescripcion(evidenciaPago.getDescripcion());
        evidencia.setEvidencia(evidenciaPago.getEvidencia());
        evidencia.setMetodoDePago(evidenciaPago.getMetodoPago());

        return Mapper.toDTO(metodoPagoRepository.save(evidencia));
    }
}
