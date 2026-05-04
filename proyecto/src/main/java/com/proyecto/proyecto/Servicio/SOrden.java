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
    public MOrden buscarOrden(MOrden morden) throws Exception{
        try {
            Optional<MOrden> ordenEncontrada=iorden.findById(morden.getIdeOrden());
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
    public List<MOrden> buscarOrdenNombre(String nombre) throws Exception{
        try {
            return iorden.findByNombre(nombre);
        }catch(Exception error){
            throw new Exception(error.getMessage());
        }

    }
    //modificar Orden
    public MOrden editarOrden(MOrden morden)throws Exception{
        try {
            Optional<MOrden>  ordenEncontrada=iorden.findById(morden.getIdeOrden());
            if (ordenEncontrada.isPresent()) {
                MOrden NuevaOrden=ordenEncontrada.get();
                NuevaOrden.setIdeOrden(morden.getIdeOrden());
                NuevaOrden.setIdeUsuario(morden.getIdeUsuario());
                NuevaOrden.setIdeRuta(String.valueOf(morden.getIdeRuta()));
                NuevaOrden.setFecha_creacion(morden.getFecha_creacion());
                NuevaOrden.setEstado(morden.getEstado());
                NuevaOrden.setObservaciones(morden.getObservaciones());
                NuevaOrden.setTotal(morden.getTotal());
                return iorden.save(NuevaOrden);
            }else  {
                throw new Exception("Orden no encontrado");
            }
        }catch(Exception error){
            throw new Exception(error.getMessage());
        }
    }
    //eliminar orden
    public Boolean eliminarOrden(MOrden morden)throws Exception{
        try {
            Optional<MOrden>ordenEncontrada=iorden.findById(morden.getIdeOrden());
            if (ordenEncontrada.isPresent()) {
                iorden.deleteById(morden.getIdeOrden());
                return true;
            }else  {
                throw new Exception("Orden no encontrado");
            }

        }catch(Exception error){
            throw new Exception(error.getMessage());
        }
    }
}
