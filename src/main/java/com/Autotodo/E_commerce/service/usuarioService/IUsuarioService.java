package com.Autotodo.E_commerce.service.usuarioService;

import com.Autotodo.E_commerce.dto.usuario.UsuarioActulizacionDTO;
import com.Autotodo.E_commerce.dto.usuario.UsuarioRespuestaDTO;

public interface IUsuarioService {
    UsuarioRespuestaDTO getUsuarioById(Integer id);
    UsuarioRespuestaDTO saveUsuario(UsuarioRespuestaDTO usuario);
    UsuarioRespuestaDTO updateUsuario(Integer id, UsuarioActulizacionDTO usuario);
    void deleteUsuario(Integer id);
}
