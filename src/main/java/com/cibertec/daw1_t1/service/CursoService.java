package com.cibertec.daw1_t1.service;

import com.cibertec.daw1_t1.model.Curso;
import com.cibertec.daw1_t1.repository.CursoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CursoService {

    private final CursoRepository cursoRepository;

    public List<Curso> listarOrdenadoZA() {
        return cursoRepository.findAllByOrderByNombreDesc();
    }

    public Curso actualizarCurso(Long id, Curso curso) {
        Optional<Curso> cursoExistente = cursoRepository.findById(id);

        if (cursoExistente.isPresent()) {
            curso.setId(id);
            return cursoRepository.save(curso);
        }

        return null;
    }
}