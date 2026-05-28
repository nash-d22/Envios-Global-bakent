package com.proyecto.proyecto.Controlador;

import com.proyecto.proyecto.Modelo.MUsuario;
import com.proyecto.proyecto.Servicio.SUsuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuarios")
//Origen
@CrossOrigin(origins = "*")

public class CUsuario {
    @Autowired
    SUsuario sUsuario;

    //Adicionar un registro Usuario
    @PostMapping
    public ResponseEntity<?> adicionarRegistroUsuario(@RequestBody MUsuario mUsuario) throws Exception {
        try {
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(this.sUsuario.adicionarRegistroUsuario(mUsuario));
        }catch(Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }
    //Consulta de todos los registros
    @GetMapping
    public ResponseEntity<?> listarRegistroUsuario() throws Exception {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(this.sUsuario.consultaGeneralUsuario());
        }catch (Exception error){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }

    }
    //Consulta por ide
    @GetMapping("/{ideusuario}")
    public ResponseEntity<?> consultaIndividualID(@PathVariable Integer ideusuario) throws Exception {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(this.sUsuario.consultaPorId(ideusuario));
        }catch (Exception error){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }
    //Consulta Individual por nombre
    @GetMapping("/nombre/{nombre}")
    public ResponseEntity<?> consultaNombre(@PathVariable String nombre) throws Exception {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(this.sUsuario.consultaPorNombre(nombre));

        }catch (Exception error){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }
    //Modificar un registro Usuario
    @PutMapping("/{ideusuario}")
    public ResponseEntity<?> modificarRegistroUsuario(@PathVariable Integer ideusuario, @RequestBody MUsuario mUsuario) throws Exception {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(this.sUsuario.modificarRegistroUsuario(ideusuario, mUsuario));
        }catch (Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());

        }
    }
    //Eliminar registro usuario
    @DeleteMapping("/{ideusuario}")
    public ResponseEntity<?> removerRegistroUsuario(@PathVariable Integer ideusuario) throws Exception {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(this.sUsuario.eliminarRegistroUsuario(ideusuario));
        }catch (Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }
}
