package com.proyecto.proyecto.Modelo;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "Ruta")
public class MRuta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer ideruta;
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
    @OneToMany(mappedBy = "ruta")
    private List<MOrden> ordenes;
    //Constructor
    public MRuta(Integer ideRuta, String nombre, String origen, String destino, String direccion, String tiempo_estimado, String activo) {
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


    public Integer getIderuta() {
        return ideruta;
    }

    public void setIderuta(Integer ideruta) {
        this.ideruta = ideruta;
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
