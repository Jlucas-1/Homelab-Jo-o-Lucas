package com.dev.dashboard.controller;

import com.dev.dashboard.model.Todo;
import com.dev.dashboard.repository.TodoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller REST para gerenciar Todos.
 *
 * @RestController: combina @Controller + @ResponseBody (retorna JSON automaticamente)
 * @RequestMapping: define o prefixo da URL para todos os endpoints
 * @CrossOrigin: permite requisições de qualquer origem (necessário para o frontend)
 */
@RestController
@RequestMapping("/api/todos")
@CrossOrigin(origins = "*")
public class TodoController {

    // Injeção de dependência via construtor (boa prática)
    private final TodoRepository repository;

    public TodoController(TodoRepository repository) {
        this.repository = repository;
    }

    // GET /api/todos → lista todos os itens
    @GetMapping
    public List<Todo> listarTodos() {
        return repository.findAll();
    }

    // POST /api/todos → cria um novo item
    @PostMapping
    public Todo criar(@RequestBody Todo todo) {
        return repository.save(todo);
    }

    // PUT /api/todos/{id} → atualiza um item existente
    @PutMapping("/{id}")
    public ResponseEntity<Todo> atualizar(@PathVariable Long id, @RequestBody Todo dados) {
        return repository.findById(id)
                .map(todo -> {
                    todo.setTitulo(dados.getTitulo());
                    todo.setDescricao(dados.getDescricao());
                    todo.setConcluido(dados.getConcluido());
                    todo.setPrioridade(dados.getPrioridade());
                    return ResponseEntity.ok(repository.save(todo));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /api/todos/{id} → remove um item
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    // PATCH /api/todos/{id}/toggle → alterna concluído/pendente
    @PatchMapping("/{id}/toggle")
    public ResponseEntity<Todo> toggle(@PathVariable Long id) {
        return repository.findById(id)
                .map(todo -> {
                    todo.setConcluido(!todo.getConcluido());
                    return ResponseEntity.ok(repository.save(todo));
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
