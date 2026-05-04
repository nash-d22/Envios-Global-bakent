package com.proyecto.proyecto.Servicio;

import com.proyecto.proyecto.Modelo.MRuta;
import com.proyecto.proyecto.Modelo.MUsuario;
import com.proyecto.proyecto.Repositorio.IRuta;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SRuta {
    @Autowired
    IRuta iRuta;
    public  SRuta(IRuta iRuta) {this.iRuta = iRuta;}

    //Adicionar ruta
    public MRuta adicionarRuta(MRuta mRuta) throws Exception{
        try {
            return iRuta.save(mRuta);
        }catch (Exception error){
            throw  new Exception(error.getMessage());
        }
    }
    //Consultar todas las rutas
    public List<MRuta> listarRutas()throws Exception{
        try {
            return iRuta.findAll();
        }catch (Exception error){
            throw  new Exception(error.getMessage());
        }
    }

    //Consulta por llave primaria
    public MRuta Consultaid(MRuta mRuta)throws Exception{
        try{
            Optional<MRuta> rutaEncontrada=iRuta.findById(mRuta.getIderuta());
            if(rutaEncontrada.isPresent()){
                return  rutaEncontrada.get();
            }else {
                throw new Exception("Ruta no encontrada");
            }
        }catch (Exception error){
            throw  new Exception(error.getMessage());
        }
    }

    //Consulta por nombre
    public List<MRuta> listarRutasPorNombre(String nombre)throws Exception{
        try {
            return iRuta.findByNombre(nombre);
        }catch (Exception error){
            throw  new Exception(error.getMessage());
        }
    }


    //Modificar una ruta
    public MRuta editarRuta(MRuta mRuta)throws Exception{
        try {
            Optional<MRuta> rutaencontrada=iRuta.findById(mRuta.getIderuta());
            if(rutaencontrada.isPresent()){
                MRuta nuevaruta=rutaencontrada.get();
                nuevaruta.setNombre(mRuta.getNombre());
                nuevaruta.setOrigen(mRuta.getOrigen());
                nuevaruta.setDestino(mRuta.getDestino());
                nuevaruta.setDireccion((mRuta.getDireccion()));
                nuevaruta.setTiempo_estimado(mRuta.getTiempo_estimado());
                nuevaruta.setActivo(mRuta.getActivo());
                return  iRuta.save(nuevaruta);
            }else {
                throw new Exception("Ruta no encontrada");
            }

        }catch (Exception error){
            throw  new Exception(error.getMessage());
        }
    }

    //eliminar ruta
    public Boolean eliminarRuta(MRuta mRuta)throws Exception{
        try {
            Optional<MRuta> rutaencontrada=iRuta.findById(mRuta.getIderuta());
            if(rutaencontrada.isPresent()){
                iRuta.deleteById(mRuta.getIderuta());
                return true;
            }else  {
                throw new Exception("Ruta no encontrada");
            }
        }catch (Exception error){
            throw  new Exception(error.getMessage());
        }
    }


}
