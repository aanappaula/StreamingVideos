package com.poo.streamingVideos.entity;

import jakarta.persistence.*;

@Entity
public class Video {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 225, unique = true, nullable = false)
    private String titulo;

    @Column(length = 1000)
    private String descrição;

    @Column(nullable = false)
    private Integer duração;

    @ManyToOne
    private Categoria categoria;

    public Video() {
    }

    public Video(Integer id, String titulo, String descrição, Integer duração, Categoria categoria) {
        this.id = id;
        this.titulo = titulo;
        this.descrição = descrição;
        this.duração = duração;
        this.categoria = categoria;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescrição() {
        return descrição;
    }

    public void setDescrição(String descrição) {
        this.descrição = descrição;
    }

    public Integer getDuração() {
        return duração;
    }

    public void setDuração(Integer duração) {
        this.duração = duração;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
}
