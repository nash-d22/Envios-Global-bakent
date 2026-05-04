package com.proyecto.proyecto.Modelo;

import jakarta.persistence.*;

@Entity
@Table (name = "orden")
public class MOrden {
    //Atributos
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    String ideOrden;

    @Column (length = 150,nullable = false)
    String ideUsuario;
    @Column (length = 150,nullable = false)
    String fecha_creacion;
    @Column (length = 150,nullable = false)
    String estado;
    @Column (length = 150,nullable = false)
    double total;
    @Column (length = 150,nullable = false)
    String observaciones ;
    @Column (length = 150,nullable = false)
    String ideRuta;
    //Relaciones

    //Constructor
    public MOrden(String ideOrden, String ideUsuario, String fecha_creacion, String estado, double total, String observaciones, String ideRuta) {
        this.ideOrden = ideOrden;
        this.ideUsuario = ideUsuario;
        this.fecha_creacion = fecha_creacion;
        this.estado = estado;
        this.total = total;
        this.observaciones = observaciones;
        this.ideRuta = ideRuta;
    }

    public MOrden() {
    }

    //Encapsulamiento
    public String getIdeOrden() {
        return ideOrden;
    }

    public void setIdeOrden(String ideOrden) {
        this.ideOrden = ideOrden;
    }

    public String getIdeUsuario() {
        return ideUsuario;
    }

    public void setIdeUsuario(String ideUsuario) {
        this.ideUsuario = ideUsuario;
    }

    public String getFecha_creacion() {
        return fecha_creacion;
    }

    public void setFecha_creacion(String fecha_creacion) {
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
