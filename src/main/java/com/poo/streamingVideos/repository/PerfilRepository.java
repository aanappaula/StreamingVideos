package com.poo.streamingVideos.repository;

import com.poo.streamingVideos.entity.Perfil;
import com.poo.streamingVideos.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PerfilRepository extends JpaRepository<Perfil, Integer> {

    // Buscar perfis de um usuário (opcional)
    List<Perfil> findByUsuario(Usuario usuario);
}
