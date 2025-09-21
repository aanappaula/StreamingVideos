package com.poo.streamingVideos.repository;

import com.poo.streamingVideos.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import org.springframework.data.domain.Pageable;
import java.util.List;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    // Usuário que mais assistiu vídeos
    @Query("SELECT u, COUNT(v) as total " +
            "FROM Usuario u JOIN Perfil p ON p.usuario = u " +
            "JOIN Visualização v ON v.perfil = p " +
            "GROUP BY u " +
            "ORDER BY total DESC")
    List<Object[]> usuarioMaisAssistiu(Pageable pageable);
}