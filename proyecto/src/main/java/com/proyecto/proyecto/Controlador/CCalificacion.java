package com.proyecto.proyecto.Controlador;

import com.proyecto.proyecto.Modelo.MCalificacion;
import com.proyecto.proyecto.Servicio.SCalificacion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/calificacion")
@CrossOrigin(origins = "*")
public class CCalificacion {
    @Autowired
    SCalificacion sCalificacion;

    @PostMapping
    public ResponseEntity<?> adicionarRegistroCalificacion(@RequestBody MCalificacion mCalificacion) throws Exception {
        try {
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(this.sCalificacion.adicionarMCalificacion(mCalificacion));
        } catch (Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<?> listarRegistroCalificacion() throws Exception {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(this.sCalificacion.listarMCalificacion());
        } catch (Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }

    @GetMapping("/{idecalificacion}")
    public ResponseEntity<?> consultaIndividualID(@PathVariable Integer idecalificacion,MCalificacion mCalificacion) throws Exception {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(this.sCalificacion.buscarMCalificacion(mCalificacion));
        } catch (Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }

    @PutMapping("/{idecalificacion}")
    public ResponseEntity<?> modificarRegistroCalificacion(@PathVariable Integer idecalificacion, @RequestBody MCalificacion mCalificacion) throws Exception {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(this.sCalificacion.editarMCalificacion(mCalificacion));
        } catch (Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }

    @DeleteMapping("/{idecalificacion}")
    public ResponseEntity<?> removerRegistroCalificacion(@PathVariable Integer idecalificacion,MCalificacion mCalificacion) throws Exception {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(this.sCalificacion.eliminarMCalificacion(mCalificacion));
        } catch (Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }
}
