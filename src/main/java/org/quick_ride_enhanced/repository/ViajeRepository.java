package org.quick_ride_enhanced.repository;

import org.quick_ride_enhanced.model.viajeModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ViajeRepository extends JpaRepository<viajeModel, Long> {
    List<viajeModel> findByUsuario_IdUsuario(int idUsuario);
    List<viajeModel> findByConductor_IdConductor(int idConductor);
    Optional<viajeModel> findTopByUsuario_IdUsuarioOrderByIdDesc(Long idUsuario);
}
