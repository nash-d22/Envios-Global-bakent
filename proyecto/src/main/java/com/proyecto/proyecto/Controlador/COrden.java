package com.proyecto.proyecto.Controlador;

import com.proyecto.proyecto.Modelo.MOrden;
import com.proyecto.proyecto.Servicio.SOrden;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orden")
@CrossOrigin(origins = "*")
public class COrden {
    @Autowired
    SOrden sOrden;

    @PostMapping
    public ResponseEntity<?> adicionarRegistroOrden(@RequestBody MOrden mOrden) throws Exception {
        try {
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(this.sOrden.adicionarRegistroOrden(mOrden));
        } catch (Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<?> listarRegistroOrden() throws Exception {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(this.sOrden.consultaGeneralOrden());
        } catch (Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }

    @GetMapping("/{ideorden}")
    public ResponseEntity<?> consultaIndividualID(@PathVariable Integer ideorden) throws Exception {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(this.sOrden.consultaPorId(ideorden));
        } catch (Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }

    @PutMapping("/{ideorden}")
    public ResponseEntity<?> modificarRegistroOrden(@PathVariable Integer ideorden, @RequestBody MOrden mOrden) throws Exception {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(this.sOrden.modificarRegistroOrden(ideorden, mOrden));
        } catch (Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }

    @DeleteMapping("/{ideorden}")
    public ResponseEntity<?> removerRegistroOrden(@PathVariable Integer ideorden) throws Exception {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(this.sOrden.eliminarRegistroOrden(ideorden));
        } catch (Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }
}
