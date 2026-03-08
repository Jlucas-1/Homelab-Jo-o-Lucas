package com.dev.dashboard.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Entidade que representa uma Anotação/Nota.
 */
@Entity
@Table(name = "anotacoes")
public class Anotacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    @Column(columnDefinition = "TEXT")
    private String conteudo;

    private String tags; // ex: "java,spring,backend"

    @Column(name = "data_criacao")
    private LocalDateTime dataCriacao = LocalDateTime.now();

    @Column(name = "data_edicao")
    private LocalDateTime dataEdicao = LocalDateTime.now();

    // ========== Construtores ==========

    public Anotacao() {}

    // ========== Getters e Setters ==========

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getConteudo() { return conteudo; }
    public void setConteudo(String conteudo) { this.conteudo = conteudo; }

    public String getTags() { return tags; }
    public void setTags(String tags) { this.tags = tags; }

    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(LocalDateTime dataCriacao) { this.dataCriacao = dataCriacao; }

    public LocalDateTime getDataEdicao() { return dataEdicao; }
    public void setDataEdicao(LocalDateTime dataEdicao) { this.dataEdicao = dataEdicao; }
}
