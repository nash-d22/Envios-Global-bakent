package com.proyecto.proyecto.Servicio;

import com.proyecto.proyecto.Modelo.MEntrega;
import com.proyecto.proyecto.Repositorio.IEntrega;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SEntrega {
    @Autowired
    IEntrega iEntrega;
    public SEntrega(IEntrega iEntrega){this.iEntrega=iEntrega;}
    //Adicionar entrega
    public MEntrega adicionar(MEntrega mEntrega)throws Exception{
        try {
            return iEntrega.save(mEntrega);
        }catch(Exception error){
            throw new Exception(error.getMessage());
        }
    }
    //Consulta general Entrega
    public List<MEntrega> listar()throws Exception{
        try {
            return iEntrega.findAll();
        }catch(Exception error){
            throw new Exception(error.getMessage());
        }
    }
    //Consulta por llave primaria
    public MEntrega buscar(MEntrega mEntrega)throws Exception{
        try{
            Optional<MEntrega>entregaencontrada=iEntrega.findById(mEntrega.getIdentrega());
            if(entregaencontrada.isPresent()){
                return entregaencontrada.get();
            }else {
                throw new Exception("Entrega inexistente");
            }
        }catch(Exception error){
            throw new Exception(error.getMessage());
        }
    }
    //Consulta por nombre
    public List<MEntrega> listar(String nombre)throws Exception{
        try {
            return iEntrega.findByAsignacion(nombre);
        }catch(Exception error){
            throw new Exception(error.getMessage());
        }
    }
    //Editar entrega
    public MEntrega editar(MEntrega mEntrega)throws Exception{
        try {
            Optional<MEntrega>entregaencontrada=iEntrega.findById(mEntrega.getIdentrega());
            if(entregaencontrada.isPresent()){
                MEntrega nuevaEntrega=entregaencontrada.get();
                nuevaEntrega.setIdentrega(mEntrega.getIdentrega());
                nuevaEntrega.setIdeAsignacion(mEntrega.getIdeAsignacion());
                nuevaEntrega.setFoto_evidencia(mEntrega.getFoto_evidencia());
                nuevaEntrega.setUbicacion_long(mEntrega.getUbicacion_long());
                nuevaEntrega.setUbicacion_lat(mEntrega.getUbicacion_lat());
                nuevaEntrega.setMotivo_no_entrega(String.valueOf(mEntrega.getMotivo_no_entrega()));
                nuevaEntrega.setFirma_receptor(mEntrega.getFirma_receptor());
                nuevaEntrega.setFecha_entrega(mEntrega.getFecha_entrega());
                nuevaEntrega.setEntregado(mEntrega.getEntregado());
                return iEntrega.save(nuevaEntrega);

            }else {
                throw new Exception("Entrega inexistente");
            }
        }catch(Exception error){
            throw new Exception(error.getMessage());
        }
    }
    //Eliminar entraga
    public Boolean eliminar(MEntrega mEntrega)throws Exception{
        try{
            Optional<MEntrega>entregaencontrada=iEntrega.findById(mEntrega.getIdentrega());
            if(entregaencontrada.isPresent()){
                iEntrega.delete(entregaencontrada.get());
                return true;
            }else {
                throw new Exception("Entrega inexistente");
            }
        }catch(Exception error){
            throw new Exception(error.getMessage());
        }
    }
}
