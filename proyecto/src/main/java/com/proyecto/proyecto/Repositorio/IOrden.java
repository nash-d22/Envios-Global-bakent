package com.proyecto.proyecto.Repositorio;

import com.proyecto.proyecto.Modelo.MOrden;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IOrden extends JpaRepository<MOrden,Integer> {
    // List<MOrden> findByNombre(String nombre);
}
