package com.poo.streamingVideos.repository;

import com.poo.streamingVideos.StreamingVideosApplication;
import com.poo.streamingVideos.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {
}
