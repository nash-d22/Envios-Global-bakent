package com.proyecto.proyecto.Modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "Entrega")
public class MEntrega {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer identrega;
    @Column(length = 100,nullable = false)
    Integer ideAsignacion;
    @Column(length = 100,nullable = false)
    Integer fecha_entrega;
    @Column(length = 100,nullable = false)
    String firma_receptor;
    @Column(length = 250,nullable = false)
    String foto_evidencia;
    @Column(length = 50,nullable = false)
    String entregado;
    @Column(length = 100,nullable = false)
    String motivo_no_entrega;
    @Column(length = 100,nullable = false)
    Integer ubicacion_lat;
    @Column(length = 100,nullable = false)
    Integer ubicacion_long;
    //Relaciones
    @OneToOne
    @JoinColumn(name = "id_asignacion", nullable = false)
    private MAsignacion asignacion;

    @OneToOne(mappedBy = "entrega")
    private MCalificacion calificacion;
    //Constructor
    public MEntrega(Integer identrega, Integer ideAsignacion, Integer fecha_entrega, String firma_receptor, String foto_evidencia, String entregado, String motivo_no_entrega, Integer ubicacion_lat, Integer ubicacion_long) {
        this.identrega = identrega;
        this.ideAsignacion = ideAsignacion;
        this.fecha_entrega = fecha_entrega;
        this.firma_receptor = firma_receptor;
        this.foto_evidencia = foto_evidencia;
        this.entregado = entregado;
        this.motivo_no_entrega = motivo_no_entrega;
        this.ubicacion_lat = ubicacion_lat;
        this.ubicacion_long = ubicacion_long;
    }


    public MEntrega() {
    }

    //Encapsulamineto


    public Integer getIdentrega() {
        return identrega;
    }

    public void setIdentrega(Integer identrega) {
        this.identrega = identrega;
    }

    public Integer getIdeAsignacion() {
        return ideAsignacion;
    }

    public void setIdeAsignacion(Integer ideAsignacion) {
        this.ideAsignacion = ideAsignacion;
    }

    public Integer getFecha_entrega() {
        return fecha_entrega;
    }
    public void setFecha_entrega(Integer fecha_entrega) {
        this.fecha_entrega = fecha_entrega;
    }

    public String getFirma_receptor() {
        return firma_receptor;
    }
    public void setFirma_receptor(String firma_receptor) {
        this.firma_receptor = firma_receptor;
    }

    public String getFoto_evidencia() {
        return foto_evidencia;
    }
    public void setFoto_evidencia(String foto_evidencia) {
        this.foto_evidencia = foto_evidencia;
    }

    public String getEntregado() {
        return entregado;
    }
    public void setEntregado(String entregado) {
        this.entregado = entregado;
    }

    public String getMotivo_no_entrega() {
        return motivo_no_entrega;
    }
    public void setMotivo_no_entrega(String motivo_no_entrega) {
        this.motivo_no_entrega = motivo_no_entrega;
    }

    public Integer getUbicacion_lat() {
        return ubicacion_lat;
    }
    public void setUbicacion_lat(Integer ubicacion_lat) {
        this.ubicacion_lat = ubicacion_lat;
    }

    public Integer getUbicacion_long() {
        return ubicacion_long;
    }
    public void setUbicacion_long(Integer ubicacion_long) {
        this.ubicacion_long = ubicacion_long;
    }
}
