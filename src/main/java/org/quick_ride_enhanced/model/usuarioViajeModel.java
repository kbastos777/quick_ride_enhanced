package org.quick_ride_enhanced.model;

import jakarta.persistence.*;

@Entity
@Table(name="usuariosxviajes")
public class usuarioViajeModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idUsuarioViaje;
    private int idUsuario;
    private int idViaje;

    public usuarioViajeModel() {

    }

    public usuarioViajeModel(int idUsuarioViaje, int idUsuario, int idViaje) {
        this.idUsuarioViaje = idUsuarioViaje;
        this.idUsuario = idUsuario;
        this.idViaje = idViaje;
    }

    public int getIdUsuarioViaje() {
        return idUsuarioViaje;
    }

    public void setIdUsuarioViaje(int idUsuarioViaje) {
        this.idUsuarioViaje = idUsuarioViaje;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public int getIdViaje() {
        return idViaje;
    }

    public void setIdViaje(int idViaje) {
        this.idViaje = idViaje;
    }
}
