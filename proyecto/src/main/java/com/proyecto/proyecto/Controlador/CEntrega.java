package com.proyecto.proyecto.Controlador;

import com.proyecto.proyecto.Modelo.MEntrega;
import com.proyecto.proyecto.Servicio.SEntrega;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/entrega")
@CrossOrigin(origins = "*")
public class CEntrega {
    @Autowired
    SEntrega sEntrega;

    @PostMapping
    public ResponseEntity<?> adicionarRegistroEntrega(@RequestBody MEntrega mEntrega) throws Exception {
        try {
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(this.sEntrega.adicionar(mEntrega));
        } catch (Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<?> listarRegistroEntrega() throws Exception {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(this.sEntrega.listar());
        } catch (Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }

    @GetMapping("/{ideentrega}")
    public ResponseEntity<?> consultaIndividualID(@PathVariable Integer ideentrega) throws Exception {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(this.sEntrega.listar());
        } catch (Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }

    @PutMapping("/{ideentrega}")
    public ResponseEntity<?> modificarRegistroEntrega(@PathVariable Integer ideentrega, @RequestBody MEntrega mEntrega) throws Exception {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(this.sEntrega.editar( mEntrega));
        } catch (Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }

    @DeleteMapping("/{ideentrega}")
    public ResponseEntity<?> removerRegistroEntrega(MEntrega mEntrega) throws Exception {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(this.sEntrega.eliminar( mEntrega ));
        } catch (Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }
}
