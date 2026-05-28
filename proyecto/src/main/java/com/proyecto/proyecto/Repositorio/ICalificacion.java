package com.proyecto.proyecto.Repositorio;

import com.proyecto.proyecto.Modelo.MCalificacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ICalificacion extends JpaRepository<MCalificacion, Integer> {
    List<MCalificacion> findBypuntuacion(String Puntuacion);
    List<MCalificacion> findBycomentario(String comentario);
}
