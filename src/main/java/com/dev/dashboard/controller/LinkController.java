package com.dev.dashboard.controller;

import com.dev.dashboard.model.Link;
import com.dev.dashboard.repository.LinkRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/links")
@CrossOrigin(origins = "*")
public class LinkController {

    private final LinkRepository repository;

    public LinkController(LinkRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Link> listar() {
        return repository.findAll();
    }

    @PostMapping
    public Link criar(@RequestBody Link link) {
        return repository.save(link);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Link> atualizar(@PathVariable Long id, @RequestBody Link dados) {
        return repository.findById(id)
                .map(l -> {
                    l.setTitulo(dados.getTitulo());
                    l.setUrl(dados.getUrl());
                    l.setDescricao(dados.getDescricao());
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
