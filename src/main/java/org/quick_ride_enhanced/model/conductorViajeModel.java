package org.quick_ride_enhanced.model;

import jakarta.persistence.*;

@Entity
@Table(name="conductoresxviajes")
public class conductorViajeModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int conductiorViajeid;
    private int idConductor;
    private int idViaje;

    public conductorViajeModel() {

    }

    public conductorViajeModel(int conductiorViajeid, int idConductor, int idViaje) {
        this.conductiorViajeid = conductiorViajeid;
        this.idConductor = idConductor;
        this.idViaje = idViaje;
    }

    public int getIdViaje() {
        return idViaje;
    }

    public void setIdViaje(int idViaje) {
        this.idViaje = idViaje;
    }

    public int getIdConductor() {
        return idConductor;
    }

    public void setIdConductor(int idConductor) {
        this.idConductor = idConductor;
    }

    public int getConductiorViajeid() {
        return conductiorViajeid;
    }

    public void setConductiorViajeid(int conductiorViajeid) {
        this.conductiorViajeid = conductiorViajeid;
    }
}
