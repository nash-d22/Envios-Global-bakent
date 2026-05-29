package com.proyecto.proyecto.Servicio;

import com.proyecto.proyecto.Modelo.MOrden;
import com.proyecto.proyecto.Repositorio.IOrden;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SOrden {
    @Autowired
    IOrden iorden;
    public SOrden(IOrden iorden){this.iorden=iorden;}
    //Adicionar orden
    public MOrden adicionarOrden(MOrden morden)throws Exception{
        try {
             return iorden.save(morden);
        }catch(Exception error){
            throw new Exception(error.getMessage());
        }
    }
    //consulta  general de orden
    public List<MOrden> listarOrdens() throws Exception{
        try {
            return iorden.findAll();
        }catch(Exception error){
            throw new Exception(error.getMessage());
        }
    }
    //consulta por llave primaria
    public MOrden buscarOrden(Integer ideorden , MOrden mOrden) throws Exception{
        try {
            Optional<MOrden> ordenEncontrada=iorden.findById(ideorden);
            if(ordenEncontrada.isPresent()){
                return ordenEncontrada.get();
            }else {
                throw new Exception("Orden no encontrado");
            }
        }catch(Exception error){
            throw new Exception(error.getMessage());
        }
    }
    //consulta por nombre
    /*public List<MOrden> buscarOrdenNombre(String nombre) throws Exception{
        try {
            return iorden.findByNombre(nombre);
        }catch(Exception error){
            throw new Exception(error.getMessage());
        }

    }*/

    //modificar Orden
    public MOrden editarOrden(MOrden mOrden)throws Exception{
        try {
            Optional<MOrden> ordenEncontrada=iorden.findById(2);
            if(ordenEncontrada.isPresent()){
                MOrden nuevaorden=ordenEncontrada.get();
                nuevaorden.setFecha_creacion(mOrden.getFecha_creacion());
                nuevaorden.setObservaciones(mOrden.getObservaciones());
                nuevaorden.setIdeRuta(nuevaorden.getIdeRuta());
                nuevaorden.setEstado(nuevaorden.getEstado());
                nuevaorden.setTotal(nuevaorden.getTotal());
                nuevaorden.setIdeusuario(nuevaorden.getIdeusuario());
                nuevaorden.setIdeorden(nuevaorden.getIdeorden());
                return nuevaorden;

            }
            return iorden.save(new MOrden());
        }catch(Exception error){
            throw new Exception(error.getMessage());
        }
    }
        /*try {
            Optional<MOrden>  ordenEncontrada=iorden.findById(ideorden);
            if (ordenEncontrada.isPresent()) {
                MOrden nuevaorden=ordenEncontrada.get();
                nuevaorden.setEstado(mOrden.getEstado());
                nuevaorden.setTotal(mOrden.getTotal());
                nuevaorden.setObservaciones(mOrden.getObservaciones());
                nuevaorden.setIdeusuario(mOrden.getIdeusuario());
                nuevaorden.setIdeorden(mOrden.getIdeorden());
                nuevaorden.setIdeRuta(mOrden.getIdeRuta());
                nuevaorden.setFecha_creacion(());
                return iorden.save(nuevaorden);
            }else  {
                throw new Exception("Orden no encontrado");
            }
        }catch(Exception error){
            throw new Exception(error.getMessage());
        }
    }*/
    //eliminar orden
    public Boolean eliminarOrden(Integer ideorden)throws Exception{
        try {
            Optional<MOrden>ordenEncontrada=iorden.findById(ideorden);
            if (ordenEncontrada.isPresent()) {
                iorden.deleteById(ideorden);
                return true;
            }else  {
                throw new Exception("Orden no encontrado");
            }

        }catch(Exception error){
            throw new Exception(error.getMessage());
        }
    }


}
