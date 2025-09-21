package com.poo.streamingVideos.entity;

import jakarta.persistence.*;

@Entity
public class Avaliação {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private Integer nota;

    private String comentario;

    @ManyToOne
    private Perfil perfil;

    @ManyToOne
    private Video video;

    public Avaliação() {
    }

    public Avaliação(Integer id, Integer nota, String comentario, Perfil perfil, Video video) {
        this.id = id;
        this.nota = nota;
        this.comentario = comentario;
        this.perfil = perfil;
        this.video = video;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getNota() {
        return nota;
    }

    public void setNota(Integer nota) {
        this.nota = nota;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public Perfil getPerfil() {
        return perfil;
    }

    public void setPerfil(Perfil perfil) {
        this.perfil = perfil;
    }

    public Video getVideo() {
        return video;
    }

    public void setVideo(Video video) {
        this.video = video;
    }
}
