package com.proyecto.proyecto.Repositorio;

import com.proyecto.proyecto.Modelo.MRuta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IRuta extends JpaRepository<MRuta,Integer> {
    List<MRuta> findByNombre(String nombre);
}
