package com.cibertec.daw1_t1.controller;

import com.cibertec.daw1_t1.model.Docente;
import com.cibertec.daw1_t1.service.DocenteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/docente")

public class DocenteController {

    private final DocenteService docenteService;



    @GetMapping("/listar")
    public List<Docente> listarDocente(){
        return docenteService.findAll();
    }

    @GetMapping("/filtrar")
    public ResponseEntity<List<Docente>> filtrarDocentes(@RequestParam String apellido){
        List<Docente> lista = docenteService.filtrarPorApellido(apellido);

        if(lista.isEmpty()){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(lista);
    }


    @PostMapping("/crear")
    public ResponseEntity<Docente> crearDocente(@RequestBody @Valid Docente docente){
        return ResponseEntity.ok(docenteService.save(docente));
    }
}
