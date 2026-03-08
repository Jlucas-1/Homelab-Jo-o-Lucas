package com.dev.dashboard.repository;

import com.dev.dashboard.model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository para a entidade Todo.
 *
 * JpaRepository<Todo, Long> fornece automaticamente:
 *   - findAll(), findById(), save(), deleteById(), count(), etc.
 *
 * Não precisamos escrever SQL — o Spring faz tudo!
 */
@Repository
public interface TodoRepository extends JpaRepository<Todo, Long> {
}
