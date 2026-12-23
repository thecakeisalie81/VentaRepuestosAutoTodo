package com.Autotodo.E_commerce.service.movimientoService;

import com.Autotodo.E_commerce.dto.movimiento.MovimientoRegistroDTO;
import com.Autotodo.E_commerce.dto.movimiento.MovimientoRespuestaDTO;
import com.Autotodo.E_commerce.model.movimiento.MovimientoEnum;
import org.springframework.data.domain.Page;

import java.awt.print.Pageable;
import java.time.LocalDateTime;

public interface IMovimientoService {
    MovimientoRespuestaDTO getMovimientoInventario(Integer id);
    MovimientoRespuestaDTO saveMovimientoInventario(MovimientoRegistroDTO movimiento);

    Page<MovimientoRespuestaDTO> getallMovimientos(
            Pageable page,
            String producto,
            MovimientoEnum tipoMovimiento,
            LocalDateTime fechaInicial,
            LocalDateTime fechaFinal
    );
}
