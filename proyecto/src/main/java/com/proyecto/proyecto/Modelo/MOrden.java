package com.proyecto.proyecto.Modelo;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table (name = "orden")
public class MOrden {
    //Atributos
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer ideorden;

    @Column (length = 150,nullable = false)
    Integer ideusuario;
    @Column (length = 150,nullable = false)
    Integer fecha_creacion;
    @Column (length = 150,nullable = false)
    String estado;
    @Column (length = 150,nullable = false)
    double total;
    @Column (length = 150,nullable = false)
    String observaciones ;
    @Column (length = 150,nullable = false)
    String ideRuta;
    //Relaciones
    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable = false)
    @JsonBackReference
    private MUsuario usuario;

    @ManyToOne
    @JoinColumn(name = "id_ruta")
    private MRuta ruta;

    @OneToMany(mappedBy = "orden")
    private List<MPaquete> paquetes;

    @OneToOne(mappedBy = "orden")
    private MAsignacion asignacion;


    //Constructor
    public MOrden(Integer ideorden, Integer ideusuario, Integer fecha_creacion, String estado, double total, String observaciones, String ideRuta) {
        this.ideorden = ideorden;
        this.ideusuario = ideusuario;
        this.fecha_creacion = fecha_creacion;
        this.estado = estado;
        this.total = total;
        this.observaciones = observaciones;
        this.ideRuta = ideRuta;
    }

    public MOrden() {
    }

    //Encapsulamiento


    public Integer getIdeorden() {
        return ideorden;
    }

    public void setIdeorden(Integer ideOrden) {
        this.ideorden = ideOrden;
    }

    public Integer getIdeusuario() {
        return ideusuario;
    }

    public void setIdeusuario(Integer ideUsuario) {
        this.ideusuario = ideUsuario;
    }

    public Integer getFecha_creacion() {
        return fecha_creacion;
    }

    public void setFecha_creacion(Integer fecha_creacion) {
        this.fecha_creacion = fecha_creacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getIdeRuta() {
        return ideRuta;
    }

    public void setIdeRuta(String ideRuta) {
        this.ideRuta = ideRuta;
    }
}
