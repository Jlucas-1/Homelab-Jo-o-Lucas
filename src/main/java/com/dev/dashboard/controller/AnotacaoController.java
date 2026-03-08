package com.dev.dashboard.controller;

import com.dev.dashboard.model.Anotacao;
import com.dev.dashboard.repository.AnotacaoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/anotacoes")
@CrossOrigin(origins = "*")
public class AnotacaoController {

    private final AnotacaoRepository repository;

    public AnotacaoController(AnotacaoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Anotacao> listar() {
        return repository.findAll();
    }

    @PostMapping
    public Anotacao criar(@RequestBody Anotacao anotacao) {
        return repository.save(anotacao);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Anotacao> atualizar(@PathVariable Long id, @RequestBody Anotacao dados) {
        return repository.findById(id)
                .map(a -> {
                    a.setTitulo(dados.getTitulo());
                    a.setConteudo(dados.getConteudo());
                    a.setTags(dados.getTags());
                    a.setDataEdicao(LocalDateTime.now());
                    return ResponseEntity.ok(repository.save(a));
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
