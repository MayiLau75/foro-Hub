package com.example.forohub.controller;

import com.example.forohub.domain.topico.*;
import com.example.forohub.domain.curso.CursoRepository;
import com.example.forohub.domain.usuario.UsuarioRepository;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/topicos")
@SecurityRequirement(name = "bearer-key")
public class TopicoController {

    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private CursoRepository cursoRepository;

    @Transactional
    @PostMapping
    public ResponseEntity<Void> registrar(@RequestBody @Valid DatosRegistroTopico datos, UriComponentsBuilder uriBuilder) {
        var autor = usuarioRepository.getReferenceById(datos.autorId());
        var curso = cursoRepository.getReferenceById(datos.cursoId());
        var topico = new Topico(datos, autor, curso);

        topicoRepository.save(topico);

        var uri = uriBuilder.path("/topicos/{id}").buildAndExpand(topico.getId()).toUri();
        return ResponseEntity.created(uri).build();
    }

    @GetMapping
    public ResponseEntity<Page<DatosListaTopico>> listar(
            @RequestParam(required = false) String nombreCurso,
            @RequestParam(required = false) Integer anio,
            @PageableDefault(size = 10, sort = {"fechaDeCreacion"}) Pageable paginacion
    ) {
        Page<Topico> page;
        StatusTopico estadoActivo = StatusTopico.ACTIVO;

        /*if(nombreCurso != null) {
            page = topicoRepository.findByCursoNombre(nombreCurso, paginacion);
        } else {
            page = topicoRepository.findAll(paginacion);
        }*/

        if (nombreCurso != null) {
            page = topicoRepository.findByCursoNombreAndStatus(nombreCurso, estadoActivo, paginacion);
        } else {
            page = topicoRepository.findByStatus(estadoActivo, paginacion);
        }
        return ResponseEntity.ok(page.map(DatosListaTopico::new));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DatosDetalleTopico> detalle(@PathVariable Long id) {
        Topico topico = topicoRepository.getReferenceById(id);
        return ResponseEntity.ok(new DatosDetalleTopico(topico));
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity actualizarTopic(@PathVariable Long id, @RequestBody @Valid DatosActualizacionTopic datos) {
        var topicoOptional = topicoRepository.findById(id);
        if (topicoOptional.isPresent()) {
            var topico = topicoOptional.get();
            if (topico.getStatus() == StatusTopico.ACTIVO) {
                topico.actualizarInformacion(datos);
                return ResponseEntity.ok(new DatosDetalleTopico(topico));
            } else {
                return ResponseEntity.badRequest().body("Los tópicos cerrados no pueden editarse");
            }
        }
        return ResponseEntity.notFound().build();
    }


    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity eliminarTopic(@PathVariable Long id) {
        return topicoRepository.findById(id)
                .map(topico -> {
                    topicoRepository.deleteById(id);
                    return ResponseEntity.noContent().build();
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/cerrar/{id}")
    @Transactional
    public ResponseEntity cerrarTopic(@PathVariable Long id) {
        var topicoOptional = topicoRepository.findById(id);
        if (topicoOptional.isPresent()) {
            var topico = topicoRepository.getReferenceById(id);
            topico.cerrarTopico();
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
