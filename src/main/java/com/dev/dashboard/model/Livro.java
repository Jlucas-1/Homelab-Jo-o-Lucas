package com.dev.dashboard.model;

import jakarta.persistence.*;

/**
 * Entidade que representa um Livro na lista de leitura.
 */
@Entity
@Table(name = "livros")
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    private String autor;

    @Enumerated(EnumType.STRING)
    private Status status = Status.QUERO_LER;

    private Integer nota; // 1 a 5 estrelas

    @Column(columnDefinition = "TEXT")
    private String observacoes;

    private String categoria; // ex: "Java", "Algoritmos", "Ficção"

    public enum Status {
        QUERO_LER, LENDO, LIDO, PAUSADO
    }

    // ========== Construtores ==========

    public Livro() {}

    // ========== Getters e Setters ==========

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public Integer getNota() { return nota; }
    public void setNota(Integer nota) { this.nota = nota; }

    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
}
