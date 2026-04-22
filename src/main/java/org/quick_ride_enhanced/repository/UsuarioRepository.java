package org.quick_ride_enhanced.repository;

import org.quick_ride_enhanced.model.usuarioModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<usuarioModel, Integer> {

    Optional<usuarioModel> findByEmail(String email);
    Optional<usuarioModel> findById(int idUsuario);
}
