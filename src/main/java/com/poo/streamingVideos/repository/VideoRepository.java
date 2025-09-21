package com.poo.streamingVideos.repository;

import com.poo.streamingVideos.entity.Categoria;
import com.poo.streamingVideos.entity.Video;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface VideoRepository extends JpaRepository<Video, Integer> {

    // Buscar vídeos de uma categoria com ordenação
    List<Video> findByCategoria(Categoria categoria, Sort sort);

    // Top 10 vídeos mais assistidos
    @Query("SELECT v.video FROM Visualização v GROUP BY v.video ORDER BY COUNT(v) DESC")
    <Pageable>
    List<Video> findTop10MaisAssistidos(Pageable pageable);
}
