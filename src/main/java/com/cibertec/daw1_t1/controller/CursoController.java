package com.cibertec.daw1_t1.controller;

import com.cibertec.daw1_t1.model.Curso;
import com.cibertec.daw1_t1.service.CursoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/curso")
public class CursoController {
    private final CursoService cursoService;

    @GetMapping("/listar")
    public List<Curso> listarCursos(){
        return cursoService.listarOrdenadoZA();
    }

    @PutMapping("/actualizar/{id}")
    public ResponseEntity<Curso> actualizarCurso(@PathVariable Long id,
                                                 @RequestBody @Valid Curso curso){

        Curso actualizado = cursoService.actualizarCurso(id, curso);

        if(actualizado == null){
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(actualizado);
    }

    @PostMapping("/crear")
    public Object crearCurso(){
        return null;
    }
}