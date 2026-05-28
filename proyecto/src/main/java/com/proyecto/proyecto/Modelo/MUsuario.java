package com.proyecto.proyecto.Modelo;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.proyecto.proyecto.Controlador.CEntrega;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "Usuario")
public class MUsuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer ideusuario;
    @Column(length = 100,nullable = false)
    String nombre;
    @Column(length = 100,nullable = false)
    String gmail;
    @Column(length = 100,nullable = false)
    String password;
    @Column(length = 100,nullable = false)
    String telefono;
    @Column(length = 100,nullable = false)
    String direccion;
    @Column(length = 100,nullable = false)
    String rol;
    @Column(length = 100,nullable = false)
    Integer fecha_registro;
    @Column(length = 100,nullable = false)
    String estado;

    //Relaciones
    @OneToMany(mappedBy = "usuario")
    @JsonManagedReference
    private List<MOrden> ordenes;

    @OneToMany(mappedBy = "repartidor")
    private List<MAsignacion> asignaciones;

    @OneToMany(mappedBy = "usuario")
    private List<MCalificacion> calificaciones;
    //Constructor
    public MUsuario(Integer ideUsuario, String nombre, String gmail, String password, String telefono, String direccion, String rol, Integer fecha_registro, String estado) {
        this.ideusuario = ideUsuario;
        this.nombre = nombre;
        this.gmail = gmail;
        this.password = password;
        this.telefono = telefono;
        this.direccion = direccion;
        this.rol = rol;
        this.fecha_registro = fecha_registro;
        this.estado = estado;
    }
    public MUsuario() {
    }

    //Encapsulamiento


    public Integer getIdeusuario() {
        return ideusuario;
    }

    public void setIdeusuario(Integer ideusuario) {
        this.ideusuario = ideusuario;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getGmail() {
        return gmail;
    }
    public void setGmail(String gmail) {
        this.gmail = gmail;
    }

    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }

    public String getTelefono() {
        return telefono;
    }
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getRol() {
        return rol;
    }
    public void setRol(String rol) {
        this.rol = rol;
    }

    public Integer getFecha_registro() {
        return fecha_registro;
    }
    public void setFecha_registro(Integer fecha_registro) {
        this.fecha_registro = fecha_registro;
    }

    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }
}
