package com.proyecto.proyecto.Controlador;

import com.proyecto.proyecto.Modelo.MPaquete;
import com.proyecto.proyecto.Servicio.SPaquete;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/paquete")
@CrossOrigin(origins = "*")
public class CPaquete {
    @Autowired
    SPaquete sPaquete;

    @PostMapping
    public ResponseEntity<?> adicionarRegistroPaquete(@RequestBody MPaquete mPaquete) throws Exception {
        try {
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(this.sPaquete.adicionarRegistroPaquete(mPaquete));
        } catch (Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<?> listarRegistroPaquete() throws Exception {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(this.sPaquete.consultaGeneralPaquete());
        } catch (Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }

    @GetMapping("/{idepaquete}")
    public ResponseEntity<?> consultaIndividualID(@PathVariable Integer idepaquete) throws Exception {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(this.sPaquete.consultaPorId(idepaquete));
        } catch (Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }

    @PutMapping("/{idepaquete}")
    public ResponseEntity<?> modificarRegistroPaquete(@PathVariable Integer idepaquete, @RequestBody MPaquete mPaquete) throws Exception {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(this.sPaquete.modificarRegistroPaquete(idepaquete, mPaquete));
        } catch (Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }

    @DeleteMapping("/{idepaquete}")
    public ResponseEntity<?> removerRegistroPaquete(@PathVariable Integer idepaquete) throws Exception {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(this.sPaquete.eliminarRegistroPaquete(idepaquete));
        } catch (Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }
}
