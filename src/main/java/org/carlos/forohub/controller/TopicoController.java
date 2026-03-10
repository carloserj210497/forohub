package org.carlos.forohub.controller;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.carlos.forohub.domain.topico.DatosActualizarTopico;
import org.carlos.forohub.domain.topico.DatosListadoTopico;
import org.carlos.forohub.domain.topico.DatosRegistroTopico;
import org.carlos.forohub.domain.topico.Topico;
import org.carlos.forohub.domain.usuario.Usuario;
import org.carlos.forohub.repository.TopicoRepository;
import org.carlos.forohub.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping
    public List<DatosListadoTopico> listarTopicos() {
        return topicoRepository.findAll()
                .stream()
                .map(DatosListadoTopico::new)
                .toList();
    }

    @PostMapping
    @Transactional
    public ResponseEntity<String> registrarTopico(@RequestBody @Valid DatosRegistroTopico datos) {
        if (topicoRepository.existsByTituloAndMensaje(datos.titulo(), datos.mensaje())) {
            return ResponseEntity.badRequest().body("Ya existe un tópico con el mismo título y mensaje.");
        }

        Usuario usuario = usuarioRepository.findById(datos.usuarioId())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Topico topico = new Topico(
                datos.titulo(),
                datos.mensaje(),
                datos.curso(),
                usuario
        );

        topicoRepository.save(topico);

        return ResponseEntity.ok("Tópico creado correctamente.");
    }

    @PutMapping
    @Transactional
    public ResponseEntity<String> actualizarTopico(@RequestBody @Valid DatosActualizarTopico datos) {
        Topico topico = topicoRepository.findById(datos.id())
                .orElseThrow(() -> new RuntimeException("Tópico no encontrado"));

        topico.actualizarDatos(
                datos.titulo() != null ? datos.titulo() : topico.getTitulo(),
                datos.mensaje() != null ? datos.mensaje() : topico.getMensaje(),
                datos.curso() != null ? datos.curso() : topico.getCurso()
        );

        return ResponseEntity.ok("Tópico actualizado correctamente.");
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<String> eliminarTopico(@PathVariable Long id) {
        if (!topicoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        topicoRepository.deleteById(id);
        return ResponseEntity.ok("Tópico eliminado correctamente.");
    }
}