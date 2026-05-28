package com.proyecto.proyecto.Repositorio;

import com.proyecto.proyecto.Modelo.MAsignacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IAsignacion extends JpaRepository<MAsignacion, Integer> {
    List<MAsignacion> findByestado(String estado);
}
