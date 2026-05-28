package com.proyecto.proyecto.Modelo;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "Paquetes")
public class MPaquete {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer idePaquete;
    @Column(length = 100,nullable = false)
    Integer ideOrden;
    @Column(length = 250,nullable = false)
    String descripcion;
    @Column(length = 100,nullable = false)
    double peso_kg;
    @Column(length = 100,nullable = false)
    double largo_cm;
    @Column(length = 100,nullable = false)
    double ancho_cm;
    @Column(length = 100,nullable = false)
    double alto_cm;
    @Column(length = 100,nullable = false)
    String fragil;
    @Column(length = 50,nullable = false)
    String codigo_rastro;

    //Relaciones
    @ManyToOne
    @JoinColumn(name = "id_orden", nullable = false)
    private MOrden orden;
    //Constructor
    public MPaquete(Integer idePaquete, Integer ideOrden, String descripcion, double peso_kg, double lardo_cm, double ancho_cm, double alto_cm, String fragil, String codigo_rastro) {
        this.idePaquete = idePaquete;
        this.ideOrden = ideOrden;
        this.descripcion = descripcion;
        this.peso_kg = peso_kg;
        this.largo_cm = lardo_cm;
        this.ancho_cm = ancho_cm;
        this.alto_cm = alto_cm;
        this.fragil = fragil;
        this.codigo_rastro = codigo_rastro;
    }

    public MPaquete() {
    }

    //Encapsulamiento


    public Integer getIdeOrden() {
        return ideOrden;
    }

    public void setIdeOrden(Integer ideOrden) {
        this.ideOrden = ideOrden;
    }

    public Integer getIdePaquete() {
        return idePaquete;
    }

    public void setIdePaquete(Integer idePaquete) {
        this.idePaquete = idePaquete;
    }

    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getPeso_kg() {
        return peso_kg;
    }
    public void setPeso_kg(double peso_kg) {
        this.peso_kg = peso_kg;
    }

    public double getLargo_cm() {
        return largo_cm;
    }
    public void setLargo_cm(double lardo_cm) {
        this.largo_cm = lardo_cm;
    }

    public double getAncho_cm() {
        return ancho_cm;
    }
    public void setAncho_cm(double ancho_cm) {
        this.ancho_cm = ancho_cm;
    }

    public double getAlto_cm() {
        return alto_cm;
    }
    public void setAlto_cm(double alto_cm) {
        this.alto_cm = alto_cm;
    }

    public String getFragil() {
        return fragil;
    }
    public void setFragil(String fragil) {
        this.fragil = fragil;
    }

    public String getCodigo_rastro() {
        return codigo_rastro;
    }
    public void setCodigo_rastro(String codigo_rastro) {
        this.codigo_rastro = codigo_rastro;
    }
}
