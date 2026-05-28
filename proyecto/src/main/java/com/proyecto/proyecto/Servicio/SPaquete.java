package com.proyecto.proyecto.Servicio;

import com.proyecto.proyecto.Modelo.MPaquete;
import com.proyecto.proyecto.Repositorio.IPaquete;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SPaquete {
    @Autowired
    IPaquete ipaquete;
    public SPaquete(IPaquete ipaquete) {this.ipaquete = ipaquete;}
    //Adicionar paquete
    public MPaquete adicionarpaquete(MPaquete mpaquete) throws Exception{
        try {
            return ipaquete.save(mpaquete);
        }catch(Exception error){
            throw  new Exception(error.getMessage());
        }
    }
    //colsulta general de paquete
    public List<MPaquete> listarPaquetes() throws Exception{
        try {
            return ipaquete.findAll();
        }catch(Exception error){
            throw  new Exception(error.getMessage());
        }
    }
    //consulta por llave primaria
    public MPaquete buscarPaquete( MPaquete mPaquete) throws Exception{
        try {
            Optional<MPaquete> paqueteEncontrado=ipaquete.findById(mPaquete.getIdePaquete());
            if(paqueteEncontrado.isPresent()){
                return paqueteEncontrado.get();
            }else {
                throw new Exception("Paquete no encontrado");
            }
        }catch(Exception error){
            throw  new Exception(error.getMessage());
        }
    }
    //colsulta paquete por nombre
    /*
    public List<MPaquete> buscarPaquetespornombre(String nombre ) throws Exception{
        try {
            return ipaquete.findByNombre(nombre);
        }catch(Exception error){
            throw  new Exception(error.getMessage());
        }
    } */

    //modificar paquete
    public MPaquete editarPaquete(MPaquete mPaquete) throws Exception{
        try {
            Optional<MPaquete>paqueteEncontrado=ipaquete.findById(mPaquete.getIdePaquete());
            if(paqueteEncontrado.isPresent()){
                MPaquete paqueteEditado=paqueteEncontrado.get();
                paqueteEditado.setIdePaquete(mPaquete.getIdePaquete());
                paqueteEditado.setIdeOrden(mPaquete.getIdeOrden());
                paqueteEditado.setDescripcion(mPaquete.getDescripcion());
                paqueteEditado.setPeso_kg(mPaquete.getPeso_kg());
                paqueteEditado.setLargo_cm(mPaquete.getLargo_cm());
                paqueteEditado.setAlto_cm(mPaquete.getAlto_cm());
                paqueteEditado.setAncho_cm(mPaquete.getAncho_cm());
                paqueteEditado.setFragil(mPaquete.getFragil());
                paqueteEditado.setCodigo_rastro(mPaquete.getCodigo_rastro());
                return ipaquete.save(paqueteEditado);
            }else  {
                throw new Exception("Paquete no existe");
            }

        }catch(Exception error){
            throw  new Exception(error.getMessage());
        }
    }
    //Elimar paquete
    public Boolean eliminarPaquete(MPaquete mPaquete) throws Exception{
        try{
            Optional<MPaquete> paqueteEncontrado=ipaquete.findById(mPaquete.getIdePaquete());
            if(paqueteEncontrado.isPresent()){
                ipaquete.deleteById(mPaquete.getIdePaquete());
                return true;
            }else {
                throw new Exception("Paquete no existe");
            }
        }catch(Exception error){
            throw  new Exception(error.getMessage());
        }
    }
}
