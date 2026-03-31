package com.cibertec.daw1_t1.service;

import com.cibertec.daw1_t1.model.Docente;
import com.cibertec.daw1_t1.repository.DocenteRepository;
import lombok.RequiredArgsConstructor;
import org.antlr.v4.runtime.tree.pattern.ParseTreePattern;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DocenteService {

    private final DocenteRepository docenteRepository;

    public List<Docente> findAll() {
        return docenteRepository.findAll();
    }

    public List<Docente> filtrarPorApellido(String apellido) {
        return docenteRepository.findByApellidosStartingWith(apellido);
    }

    public Docente save(Docente docente) {
        return docenteRepository.save(docente);
    }
}