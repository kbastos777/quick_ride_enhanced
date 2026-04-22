package org.quick_ride_enhanced.model;

import jakarta.persistence.*;

@Entity
public class viajeModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String origen;
    private String destino;
    private float distanciaKm;
    private float tarifa;

    @Enumerated(EnumType.STRING)
    private EstadoViaje estado;

    private Integer calificacion;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private usuarioModel usuario;

    @ManyToOne
    @JoinColumn(name = "conductor_id")
    private conductorModel conductor;


    public Long getId() {
        return id;
    }

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public float getDistanciaKm() {
        return distanciaKm;
    }

    public void setDistanciaKm(float distanciaKm) {
        this.distanciaKm = distanciaKm;
    }

    public double getTarifa() {
        return tarifa;
    }

    public void setTarifa(float tarifa) {
        this.tarifa = tarifa;
    }

    public EstadoViaje getEstado() {
        return estado;
    }

    public void setEstado(EstadoViaje estado) {
        this.estado = estado;
    }

    public Integer getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(Integer calificacion) {
        this.calificacion = calificacion;
    }

    public usuarioModel getUsuario() {
        return usuario;
    }

    public void setUsuario(usuarioModel usuario) {
        this.usuario = usuario;
    }

    public conductorModel getConductor() {
        return conductor;
    }

    public void setConductor(conductorModel conductor) {
        this.conductor = conductor;
    }
}
