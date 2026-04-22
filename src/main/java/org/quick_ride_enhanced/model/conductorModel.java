package org.quick_ride_enhanced.model;

import jakarta.persistence.*;

@Entity
@Table(name="conductores")
public class conductorModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idConductor;
    private String nombre;
    private String placaVehiculo;
    private boolean disponible;

    public conductorModel() {

    }

    public conductorModel(boolean disponible, String placaVehiculo, String nombre, Integer idConductor) {
        this.disponible = disponible;
        this.placaVehiculo = placaVehiculo;
        this.nombre = nombre;
        this.idConductor = idConductor;
    }

    public Integer getIdConductor() {
        return idConductor;
    }

    public void setIdConductor(Integer idConductor) {
        this.idConductor = idConductor;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPlacaVehiculo() {
        return placaVehiculo;
    }

    public void setPlacaVehiculo(String placaVehiculo) {
        this.placaVehiculo = placaVehiculo;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
}
