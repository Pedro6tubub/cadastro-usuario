package com.pedroaz.cadastro_usuario.infraestructure.repository;

import com.pedroaz.cadastro_usuario.infraestructure.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
}
