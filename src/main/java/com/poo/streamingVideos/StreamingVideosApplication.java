package com.poo.streamingVideos;

import com.poo.streamingVideos.entity.*;
import com.poo.streamingVideos.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.time.LocalDateTime;
import java.util.List;

@SpringBootApplication
public class StreamingVideosApplication {

	public static void main(String[] args) {
		SpringApplication.run(StreamingVideosApplication.class, args);
	}

	@Bean
	CommandLineRunner run(
			UsuarioRepository usuarioRepo,
			PerfilRepository perfilRepo,
			CategoriaRepository categoriaRepo,
			VideoRepository videoRepo,
			AvaliaçãoRepository avaliaçãoRepo,
			VisualizaçãoRepository visualizaçãoRepo
	) {
		return args -> {
			// ====================
			// Usuários
			// ====================
			Usuario u1 = usuarioRepo.save(new Usuario(null, "Ana Paula", "ana@gmail.com", "12345", LocalDateTime.now()));
			Usuario u2 = usuarioRepo.save(new Usuario(null, "Inês Gomes", "ines@gmail.com", "54321", LocalDateTime.now()));
			Usuario u3 = usuarioRepo.save(new Usuario(null, "Julio Cesar", "julio@gmail.com", "98765", LocalDateTime.now()));

			// ====================
			// Perfis
			// ====================
			Perfil p1 = perfilRepo.save(new Perfil(null, "aninha123", u1));
			Perfil p2 = perfilRepo.save(new Perfil(null, "ines123", u2));
			Perfil p3 = perfilRepo.save(new Perfil(null, "julio123", u3));

			// ====================
			// Categorias
			// ====================
			Categoria c1 = categoriaRepo.save(new Categoria(null, "Comédia"));
			Categoria c2 = categoriaRepo.save(new Categoria(null, "Drama"));
			Categoria c3 = categoriaRepo.save(new Categoria(null, "Ação"));

			// ====================
			// Vídeos
			// ====================
			Video v1 = videoRepo.save(new Video(null, "Vídeo Engraçado", "Vídeo de comédia", 120, c1));
			Video v2 = videoRepo.save(new Video(null, "Filme Dramático", "Filme emocionante", 90, c2));
			Video v3 = videoRepo.save(new Video(null, "Ação Radical", "Filme cheio de ação", 110, c3));

			// ====================
			// Avaliações
			// ====================
			avaliaçãoRepo.save(new Avaliação(null, 5, "Excelente!", p1, v1));
			avaliaçãoRepo.save(new Avaliação(null, 4, "Bom", p2, v2));
			avaliaçãoRepo.save(new Avaliação(null, 3, "Regular", p3, v3));

			// ====================
			// Visualizações
			// ====================
			visualizaçãoRepo.save(new Visualização(null, LocalDateTime.now(), 100, p1, v1));
			visualizaçãoRepo.save(new Visualização(null, LocalDateTime.now(), 50, p2, v2));
			visualizaçãoRepo.save(new Visualização(null, LocalDateTime.now(), 80, p3, v3));

			// ====================
			// Listar usuários e perfis
			// ====================
			System.out.println("Usuários cadastrados:");
			usuarioRepo.findAll().forEach(u -> System.out.println(u.getId() + " - " + u.getNome() + " - " + u.getEmail()));

			System.out.println("Perfis cadastrados:");
			perfilRepo.findAll().forEach(p -> System.out.println(p.getId() + " - " + p.getNome_perfil() + " - Usuario: " + p.getUsuario().getNome()));

			// ====================
			// Consultas / Prints
			// ====================

			// 1 - Buscar vídeos pelo título com ordenação
			System.out.println("\nVídeos ordenados pelo título (ascendente):");
			videoRepo.findAll(Sort.by("titulo")).forEach(v -> System.out.println(v.getTitulo()));

			System.out.println("\nVídeos ordenados pelo título (descendente):");
			videoRepo.findAll(Sort.by(Sort.Direction.DESC, "titulo")).forEach(v -> System.out.println(v.getTitulo()));

			// 2️ - Todos os vídeos de uma categoria ordenado pelo título
			System.out.println("\nVídeos da categoria Comédia:");
			videoRepo.findByCategoria(c1, Sort.by("titulo")).forEach(v -> System.out.println(v.getTitulo()));

			// 3️ - Top 10 vídeos mais bem avaliados
			System.out.println("\nTop 10 vídeos mais bem avaliados:");
			avaliaçãoRepo.findAll(PageRequest.of(0, 10, Sort.by(Sort.Direction.DESC, "nota")))
					.forEach(a -> System.out.println(a.getVideo().getTitulo() + " - Nota: " + a.getNota()));

			// 4️ - Top 10 vídeos mais assistidos
			System.out.println("\nTop 10 vídeos mais assistidos:");
			videoRepo.findTop10MaisAssistidos(PageRequest.of(0, 10))
					.forEach(v -> System.out.println(v.getTitulo()));

			// 5️ - Usuário que mais assistiu vídeos
			System.out.println("\nUsuário que mais assistiu vídeos:");
			List<Object[]> topUsuarios = usuarioRepo.usuarioMaisAssistiu(PageRequest.of(0,1));
			if (!topUsuarios.isEmpty()) {
				Object[] top = topUsuarios.get(0);
				Usuario topUsuario = (Usuario) top[0];
				Long totalAssistidos = (Long) top[1];
				System.out.println(topUsuario.getNome() + " - Total assistidos: " + totalAssistidos);
			}
		};
	}
}
