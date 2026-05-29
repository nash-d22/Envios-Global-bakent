package com.proyecto.proyecto.Controlador;

import com.proyecto.proyecto.Modelo.MAsignacion;
import com.proyecto.proyecto.Servicio.SAsignacion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/asignacion")
@CrossOrigin(origins = "*")
public class CAsignacion {
    @Autowired
    SAsignacion sAsignacion;

    @PostMapping
    public ResponseEntity<?> adicionarRegistroAsignacion(@RequestBody MAsignacion mAsignacion) throws Exception {
        try {
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(this.sAsignacion.adicionar(mAsignacion));
        } catch (Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<?> listarRegistroAsignacion() throws Exception {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(this.sAsignacion.listar());
        } catch (Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }

    @GetMapping("/{ideasignacion}")
    public ResponseEntity<?> consultaIndividualID(MAsignacion mAsignacion) throws Exception {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(this.sAsignacion.buscarporide(mAsignacion));
        } catch (Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }

    @PutMapping("/{ideasignacion}")
    public ResponseEntity<?> modificarRegistroAsignacion(@PathVariable Integer ideasignacion, @RequestBody MAsignacion mAsignacion) throws Exception {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(this.sAsignacion.editar(mAsignacion));
        } catch (Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }

    @DeleteMapping("/{ideasignacion}")
    public ResponseEntity<?> removerRegistroAsignacion(MAsignacion mAsignacion) throws Exception {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(this.sAsignacion.eliminar(mAsignacion));
        } catch (Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }
}
