package com.proyecto.proyecto.Servicio;

import com.proyecto.proyecto.Modelo.MCalificacion;
import com.proyecto.proyecto.Repositorio.ICalificacion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SCalificacion {
    @Autowired
    ICalificacion iCalificacion;
    public SCalificacion(ICalificacion icCalificacion){this.iCalificacion=iCalificacion;}
    //Adicionar claificacion
    public MCalificacion adicionarMCalificacion(MCalificacion mCalificacion)throws Exception{
        try{
            return iCalificacion.save(mCalificacion);
        }catch(Exception error){
            throw new Exception(error.getMessage());
        }
    }
    //Consulta general
    public List<MCalificacion> listarMCalificacion()throws Exception{
        try{
            return iCalificacion.findAll();
        }catch(Exception error){
            throw new Exception(error.getMessage());
        }
    }
    //consulta por llave primaria
    public MCalificacion buscarMCalificacion(MCalificacion mCalificacion)throws Exception{
        try{
            Optional<MCalificacion>calificacionencontrada=iCalificacion.findById(Integer.valueOf(mCalificacion.getIdcalificacion()));
            if(calificacionencontrada.isPresent()){
                return calificacionencontrada.get();

            }else {
                throw new Exception("Calificacion no encontrada");
            }
        }catch(Exception error){
            throw new Exception(error.getMessage());
        }
    }
    //consulta por nombre
    public List<MCalificacion> buscarpornombre(String nombre)throws Exception{
        try{
            return iCalificacion.findBypuntuacion(nombre);

        }catch(Exception error){
            throw new Exception(error.getMessage());
        }

    }
    //editar calificacion
    public MCalificacion editarMCalificacion(MCalificacion mCalificacion)throws Exception{
        try{
            Optional<MCalificacion>calificacionencontrada=iCalificacion.findById(Integer.valueOf(mCalificacion.getIdcalificacion()));
            if(calificacionencontrada.isPresent()){
                MCalificacion nuevaCalificacion=calificacionencontrada.get();
                nuevaCalificacion.setIdcalificacion(mCalificacion.getIdcalificacion());
                nuevaCalificacion.setIdentrega(mCalificacion.getIdentrega());
                nuevaCalificacion.setIdusuario(mCalificacion.getIdusuario());
                nuevaCalificacion.setComentario(mCalificacion.getComentario());
                nuevaCalificacion.setFecha(mCalificacion.getFecha());
                nuevaCalificacion.setPuntuacion(mCalificacion.getPuntuacion());
                return iCalificacion.save(nuevaCalificacion);
            }else {
                throw new Exception("Calificacion no encontrada");
            }

        }catch(Exception error){
            throw new Exception(error.getMessage());
        }
    }
    //Eliminar calificacion
    public Boolean  eliminarMCalificacion(MCalificacion mCalificacion)throws Exception{
        try{
            iCalificacion.delete(mCalificacion);
            return true;
        }catch(Exception error){
            throw new Exception(error.getMessage());
        }
    }
}
