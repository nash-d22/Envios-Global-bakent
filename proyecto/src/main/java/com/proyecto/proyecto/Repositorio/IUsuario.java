package com.proyecto.proyecto.Repositorio;

import com.proyecto.proyecto.Modelo.MUsuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IUsuario extends JpaRepository<MUsuario,Integer> {
    List<MUsuario> findByNombre(String nombre);
}
