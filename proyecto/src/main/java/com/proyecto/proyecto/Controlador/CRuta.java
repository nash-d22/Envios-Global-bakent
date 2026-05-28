package com.proyecto.proyecto.Controlador;

import com.proyecto.proyecto.Modelo.MRuta;
import com.proyecto.proyecto.Servicio.SRuta;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ruta")
@CrossOrigin(origins = "*")
public class CRuta {
    @Autowired
    SRuta sRuta;

    @PostMapping
    public ResponseEntity<?> adicionarRegistroRuta(@RequestBody MRuta mRuta) throws Exception {
        try {
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(this.sRuta.adicionarRegistroRuta(mRuta));
        } catch (Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<?> listarRegistroRuta() throws Exception {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(this.sRuta.consultaGeneralRuta());
        } catch (Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }

    @GetMapping("/{ideruta}")
    public ResponseEntity<?> consultaIndividualID(@PathVariable Integer ideruta) throws Exception {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(this.sRuta.consultaPorId(ideruta));
        } catch (Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }

    @PutMapping("/{ideruta}")
    public ResponseEntity<?> modificarRegistroRuta(@PathVariable Integer ideruta, @RequestBody MRuta mRuta) throws Exception {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(this.sRuta.modificarRegistroRuta(ideruta, mRuta));
        } catch (Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }

    @DeleteMapping("/{ideruta}")
    public ResponseEntity<?> removerRegistroRuta(@PathVariable Integer ideruta) throws Exception {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(this.sRuta.eliminarRegistroRuta(ideruta));
        } catch (Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }
}
