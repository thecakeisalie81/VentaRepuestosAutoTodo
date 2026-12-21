package com.Autotodo.E_commerce.repository.usuarioRepository;

import com.Autotodo.E_commerce.model.usuarios.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IUsuarioRepository extends JpaRepository<Usuario, Integer> {
}
