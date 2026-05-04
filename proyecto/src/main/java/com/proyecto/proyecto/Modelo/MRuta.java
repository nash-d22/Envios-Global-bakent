package com.proyecto.proyecto.Modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "Ruta")
public class MRuta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    String ideruta;
    @Column(length = 100,nullable = false)
    String Nombre;
    @Column(length = 150,nullable = false)
    String origen;
    @Column(length = 150,nullable = false)
    String destino;
    @Column(length = 150,nullable = false)
    String direccion;
    @Column(length = 150,nullable = false)
    String tiempo_estimado;
    @Column(length = 150,nullable = false)
    String activo ;

    //Relaciones

    //Constructor
    public MRuta(String ideRuta, String nombre, String origen, String destino, String direccion, String tiempo_estimado, String activo) {
        this.ideruta = ideRuta;
        Nombre = nombre;
        this.origen = origen;
        this.destino = destino;
        this.direccion = direccion;
        this.tiempo_estimado = tiempo_estimado;
        this.activo = activo;
    }

    public MRuta() {
    }

    //Encapsulamiento
    public String getIderuta() {
        return ideruta;
    }
    public void setIderuta(String ideRuta) {
        this.ideruta = ideRuta;
    }

    public String getNombre() {
        return Nombre;
    }
    public void setNombre(String nombre) {
        Nombre = nombre;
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

    public String getDireccion() {
        return direccion;
    }
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTiempo_estimado() {
        return tiempo_estimado;
    }
    public void setTiempo_estimado(String tiempo_estimado) {
        this.tiempo_estimado = tiempo_estimado;
    }

    public String getActivo() {
        return activo;
    }
    public void setActivo(String activo) {
        this.activo = activo;
    }
}
