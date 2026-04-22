package org.quick_ride_enhanced.repository;

import org.quick_ride_enhanced.model.conductorModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public interface ConductorRepository extends JpaRepository<conductorModel, Integer> {

    // Buscar conductores disponibles
    List<conductorModel> findByDisponibleTrue();

    // Buscar un conductor disponible (para asignar viaje)
    Optional<conductorModel> findFirstByDisponibleTrue();

}
