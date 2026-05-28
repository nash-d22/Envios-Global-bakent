package com.proyecto.proyecto.Modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "Asignacion")
public class MAsignacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer ideasignacion;
    @Column(length = 100,nullable = false)
    String ideOrden;
    @Column(length = 100,nullable = false)
    String iderepartidor;
    @Column(length = 100,nullable = false)
    Integer fecha_asignacion;
    @Column(length = 100,nullable = false)
    String estado;
    @Column(length = 100,nullable = false)
    String notas_intarnas;

    //Relaciones
    @OneToOne
    @JoinColumn(name = "id_orden", nullable = false)
    private MOrden orden;

    @ManyToOne
    @JoinColumn(name = "id_repartidor", nullable = false)
    private MUsuario repartidor;

    @OneToOne(mappedBy = "asignacion")
    private MEntrega entrega;
    //Constructor
    public MAsignacion(Integer ideasignacion, String ideOrden, String iderepartidor, Integer fecha_asignacion, String estado, String notas_intarnas) {
        this.ideasignacion = ideasignacion;
        this.ideOrden = ideOrden;
        this.iderepartidor = iderepartidor;
        this.fecha_asignacion = fecha_asignacion;
        this.estado = estado;
        this.notas_intarnas = notas_intarnas;
    }

    public MAsignacion() {
    }

    //Encapsulamiento
        public Integer getIdeasignacion() {
        return ideasignacion;
    }

    public void setIdeasignacion(Integer ideasignacion) {
        this.ideasignacion = ideasignacion;
    }

    public String getIdeOrden() {
        return ideOrden;
    }

    public void setIdeOrden(String ideOrden) {
        this.ideOrden = ideOrden;
    }

    public String getIderepartidor() {
        return iderepartidor;
    }

    public void setIderepartidor(String iderepartidor) {
        this.iderepartidor = iderepartidor;
    }

    public Integer getFecha_asignacion() {
        return fecha_asignacion;
    }

    public void setFecha_asignacion(Integer fecha_asignacion) {
        this.fecha_asignacion = fecha_asignacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getNotas_intarnas() {
        return notas_intarnas;
    }

    public void setNotas_intarnas(String notas_intarnas) {
        this.notas_intarnas = notas_intarnas;
    }
}
