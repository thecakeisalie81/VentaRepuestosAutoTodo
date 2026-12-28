package com.Autotodo.E_commerce.service.metodoPagoService;

import com.Autotodo.E_commerce.dto.medotoPago.MetodoPagoRegistroDTO;
import com.Autotodo.E_commerce.dto.medotoPago.MetodoPagoRespuestaDTO;

public interface IMetodoDePagoService {
    MetodoPagoRespuestaDTO getMetodoDePago(Integer id);
    MetodoPagoRespuestaDTO saveMetodoDePago(MetodoPagoRegistroDTO evidenciaPago);
    MetodoPagoRespuestaDTO updateMetodoDePago(Integer id, MetodoPagoRegistroDTO evidenciaPago);
}
