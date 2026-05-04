package com.proyecto.proyecto.Repositorio;

import com.proyecto.proyecto.Modelo.MPaquete;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IPaquete extends JpaRepository<MPaquete, String> {
    List<MPaquete> findByNombre(String nombre);
}
