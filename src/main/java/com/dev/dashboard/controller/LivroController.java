package com.dev.dashboard.controller;

import com.dev.dashboard.model.Livro;
import com.dev.dashboard.repository.LivroRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/livros")
@CrossOrigin(origins = "*")
public class LivroController {

    private final LivroRepository repository;

    public LivroController(LivroRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Livro> listar() {
        return repository.findAll();
    }

    @PostMapping
    public Livro criar(@RequestBody Livro livro) {
        return repository.save(livro);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Livro> atualizar(@PathVariable Long id, @RequestBody Livro dados) {
        return repository.findById(id)
                .map(l -> {
                    l.setTitulo(dados.getTitulo());
                    l.setAutor(dados.getAutor());
                    l.setStatus(dados.getStatus());
                    l.setNota(dados.getNota());
                    l.setObservacoes(dados.getObservacoes());
                    l.setCategoria(dados.getCategoria());
                    return ResponseEntity.ok(repository.save(l));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
