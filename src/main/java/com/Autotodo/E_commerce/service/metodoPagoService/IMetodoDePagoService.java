package com.Autotodo.E_commerce.service.metodoPagoService;

import com.Autotodo.E_commerce.dto.medotoPago.MetodoPagoRegistroDTO;
import com.Autotodo.E_commerce.dto.medotoPago.MetodoPagoRespuesta;

public interface IMetodoDePagoService {
    MetodoPagoRespuesta getMetodoDePago(Integer id);
    MetodoPagoRespuesta saveMetodoDePago(MetodoPagoRegistroDTO evidenciaPago);
}
