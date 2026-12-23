package com.Autotodo.E_commerce.service.marcaService;

import com.Autotodo.E_commerce.dto.marca.MarcaActualizacionDTO;
import com.Autotodo.E_commerce.dto.marca.MarcaRegistroDTO;
import com.Autotodo.E_commerce.dto.marca.MarcaRespuestaDTO;

public interface IMarcaService {
    MarcaRespuestaDTO getMarca(Integer id);
    MarcaRespuestaDTO saveMarca(MarcaRegistroDTO marca);
    MarcaRespuestaDTO updateMarca(Integer id, MarcaActualizacionDTO marca);
    void deleteMarca(Integer id);
}
