package com.proyecto.proyecto.Servicio;


import com.proyecto.proyecto.Modelo.MUsuario;
import com.proyecto.proyecto.Repositorio.IUsuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SUsuario {
    @Autowired
    IUsuario iUsuario;
    public SUsuario(IUsuario iUsuario) {this.iUsuario = iUsuario; }

    //Adicionar un registro usuario
    public MUsuario adicionarRegistroUsuario(MUsuario mUsuario) throws  Exception {
        try {
            return iUsuario.save(mUsuario);
        }catch(Exception error) {
            throw  new Exception(error.getMessage());
        }
    }

    //Consulta de todos los registros del usuario
    public List<MUsuario> consultaGeneralUsuario() throws  Exception{
        try {
            return iUsuario.findAll();
        }catch(Exception error) {
            throw  new Exception(error.getMessage());
        }

    }

    //Consulta individual por llave primaria
    public MUsuario consultaPorId(Integer ideusuario) throws  Exception{
        try {
            Optional<MUsuario> registroEncontrado=iUsuario.findById(ideusuario);
            if(registroEncontrado.isPresent()){
                return registroEncontrado.get();
            }else {
                throw new Exception("Registro no encontrado");
            }
        }catch(Exception error) {
            throw  new Exception(error.getMessage());
        }
    }

    //Consulta un registro por nombre
    public List<MUsuario> consultaPorNombre(String nombre) throws  Exception{
        try {
            return iUsuario.findByNombre(nombre);
        }catch(Exception error) {
            throw  new Exception(error.getMessage());
        }
    }

    //Modificar un registro
    public MUsuario modificarRegistroUsuario(Integer ideusuario,MUsuario mUsuario) throws  Exception{
        try{
            Optional<MUsuario>  registroEncontrado=iUsuario.findById(ideusuario);
            if(registroEncontrado.isPresent()){
                MUsuario nuevoRegistro=registroEncontrado.get();
                nuevoRegistro.setIdeusuario(mUsuario.getIdeusuario());
                nuevoRegistro.setNombre(mUsuario.getNombre());
                nuevoRegistro.setGmail(mUsuario.getGmail());
                nuevoRegistro.setPassword(mUsuario.getPassword());
                nuevoRegistro.setTelefono(mUsuario.getTelefono());
                nuevoRegistro.setDireccion((mUsuario.getDireccion()));
                nuevoRegistro.setRol(mUsuario.getRol());
                nuevoRegistro.setEstado(mUsuario.getEstado());
                nuevoRegistro.setFecha_registro(mUsuario.getFecha_registro());
                return iUsuario.save(nuevoRegistro);
            }else  {
                throw new Exception("No se puede modificar el registro porque  no existe");
            }
        }catch(Exception error) {
            throw  new Exception(error.getMessage());
        }
    }

    //Eliminar un registro
    public Boolean eliminarRegistroUsuario(Integer ideusuario) throws  Exception{
        try {
            Optional<MUsuario> registroEncontrado=iUsuario.findById(ideusuario);
            if(registroEncontrado.isPresent()){
                iUsuario.deleteById(ideusuario);
                return true;
            }else  {
                throw new Exception("No se pudo eliminar el registro porque  no existe");
            }
        }catch(Exception error) {
            throw  new Exception(error.getMessage());
        }
    }
}
