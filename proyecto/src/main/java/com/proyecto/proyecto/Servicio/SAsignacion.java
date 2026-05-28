package com.proyecto.proyecto.Servicio;

import com.proyecto.proyecto.Modelo.MAsignacion;
import com.proyecto.proyecto.Repositorio.IAsignacion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SAsignacion {
    @Autowired
    IAsignacion iAsignacion;
    public SAsignacion(IAsignacion iAsignacion) {this.iAsignacion = iAsignacion;}
    //Adicionar asignacion
    public MAsignacion adicionar (MAsignacion mAsignacion) throws Exception{
        try{
            return iAsignacion.save(mAsignacion);
        } catch(Exception error){
            throw new Exception(error.getMessage());
        }
    }
    //Consulta general
    public List<MAsignacion>listar () throws Exception{
        try {
            return iAsignacion.findAll();
        }catch(Exception error){
            throw new Exception(error.getMessage());
        }
    }
    //consulta por llave
    public MAsignacion buscarporide (MAsignacion mAsignacion) throws Exception{
        try {
            Optional<MAsignacion> asignacionEncontrada=iAsignacion.findById(mAsignacion.getIdeasignacion());
            if(asignacionEncontrada.isPresent()){
                return asignacionEncontrada.get();
            }else {
                throw new Exception("asignacion no encontrada");
            }
        }catch (Exception error){
            throw new Exception(error.getMessage());
        }
    }
    //Consulta por nombre
    public List<MAsignacion> buscarpornombre(MAsignacion mAsignacion) throws Exception{
        try{
            return iAsignacion.findByestado(mAsignacion.getEstado());
        }catch(Exception error){
            throw new Exception(error.getMessage());
        }

    }
    //editar asignacion
    public MAsignacion editar(MAsignacion mAsignacion) throws Exception{
        try {
            Optional<MAsignacion>asignacionEncontrada=iAsignacion.findById(mAsignacion.getIdeasignacion());
            if(asignacionEncontrada.isPresent()){
                MAsignacion nuevaAsignacion=asignacionEncontrada.get();
                nuevaAsignacion.setEstado(mAsignacion.getEstado());
                nuevaAsignacion.setIdeasignacion(mAsignacion.getIdeasignacion());
                nuevaAsignacion.setFecha_asignacion(mAsignacion.getFecha_asignacion());
                nuevaAsignacion.setIdeOrden(mAsignacion.getIdeOrden());
                nuevaAsignacion.setIderepartidor(mAsignacion.getIderepartidor());
                nuevaAsignacion.setNotas_intarnas(mAsignacion.getNotas_intarnas());
                return iAsignacion.save(nuevaAsignacion);
            }else {
                throw new Exception("asignacion no encontrada");
            }
        }catch(Exception error){
            throw new Exception(error.getMessage());
        }
    }
    //eliminar asignacion
    public Boolean eliminar (MAsignacion mAsignacion) throws Exception{
        try {
            iAsignacion.deleteById(mAsignacion.getIdeasignacion());
            return true;
        }catch(Exception error){
            throw new Exception(error.getMessage());
        }
    }

}
