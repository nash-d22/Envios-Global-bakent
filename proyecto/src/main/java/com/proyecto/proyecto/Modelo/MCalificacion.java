package com.proyecto.proyecto.Modelo;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
@Entity
public class MCalificacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer idcalificacion ;
    @Column(length = 100,nullable = false)
    Integer identrega ;
    @Column(length = 100,nullable = false)
    Integer idusuario ;
    @Column(length = 100,nullable = false)
    Integer puntuacion;
    @Column(length = 100,nullable = false)
    String comentario;
    @Column(length = 100,nullable = false)
    String fecha;
    //Relaciones
    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable = false)
    private MUsuario usuario;

    @OneToOne
    @JoinColumn(name = "id_entrega", nullable = false)
    private MEntrega entrega;


    //Constructor
    public MCalificacion(Integer id_calificacion, Integer id_entrega, Integer id_usuario, Integer puntuacion, String comentario, String fecha) {
        this.idcalificacion = id_calificacion;
        this.identrega = id_entrega;
        this.idusuario = id_usuario;
        this.puntuacion = puntuacion;
        this.comentario = comentario;
        this.fecha = fecha;
    }

    public MCalificacion() {
    }

    //Encapsulamineto
    public Integer getIdcalificacion() {
        return idcalificacion;
    }

    public void setIdcalificacion(Integer id_calificacion) {
        this.idcalificacion = id_calificacion;
    }

    public Integer getIdentrega() {
        return identrega;
    }

    public void setIdentrega(Integer id_entrega) {
        this.identrega = id_entrega;
    }

    public Integer getIdusuario() {
        return idusuario;
    }

    public void setIdusuario(Integer id_usuario) {
        this.idusuario = id_usuario;
    }

    public Integer getPuntuacion() {
        return puntuacion;
    }

    public void setPuntuacion(Integer puntuacion) {
        this.puntuacion = puntuacion;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
}
