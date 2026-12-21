package com.Autotodo.E_commerce.repository.usuarioRepository;

import com.Autotodo.E_commerce.model.usuarios.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IClienteRepository extends JpaRepository<Cliente, Integer> {
}
