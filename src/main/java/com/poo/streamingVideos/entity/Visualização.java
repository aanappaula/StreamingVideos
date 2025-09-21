package com.poo.streamingVideos.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Visualização {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private LocalDateTime data_hora;

    @Column(nullable = false)
    private Integer progresso;

    @ManyToOne
    private Perfil perfil;

    @ManyToOne
    private Video video;

    public Visualização() {
    }

    public Visualização(Integer id, LocalDateTime data_hora, Integer progresso, Perfil perfil, Video video) {
        this.id = id;
        this.data_hora = data_hora;
        this.progresso = progresso;
        this.perfil = perfil;
        this.video = video;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDateTime getData_hora() {
        return data_hora;
    }

    public void setData_hora(LocalDateTime data_hora) {
        this.data_hora = data_hora;
    }

    public Integer getProgresso() {
        return progresso;
    }

    public void setProgresso(Integer progresso) {
        this.progresso = progresso;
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
