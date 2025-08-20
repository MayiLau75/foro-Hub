package com.example.forohub.domain.topico;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TopicoRepository extends JpaRepository <Topico, Long>{
    Page<Topico> findByCursoNombreAndStatus(String nombreCurso, StatusTopico status, Pageable paginacion);
    Page<Topico> findByStatus(StatusTopico status, Pageable paginacion);
    // Page<Topico> findByCursoNombre(String nombreCurso, Pageable paginacion);
}
