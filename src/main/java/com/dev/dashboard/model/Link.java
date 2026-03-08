package com.dev.dashboard.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Entidade que representa um Link salvo no Guarda-Links.
 */
@Entity
@Table(name = "links")
public class Link {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    @Column(nullable = false)
    private String url;

    @Column(columnDefinition = "TEXT")
    private String descricao;

    private String categoria; // ex: "Tutorial", "Documentação", "Artigo"

    @Column(name = "data_salvo")
    private LocalDateTime dataSalvo = LocalDateTime.now();

    // ========== Construtores ==========

    public Link() {}

    // ========== Getters e Setters ==========

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public LocalDateTime getDataSalvo() { return dataSalvo; }
    public void setDataSalvo(LocalDateTime dataSalvo) { this.dataSalvo = dataSalvo; }
}
