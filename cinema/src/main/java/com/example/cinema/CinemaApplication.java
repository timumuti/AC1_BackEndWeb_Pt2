package com.example.cinema;

import com.example.cinema.Models.diretores;
import com.example.cinema.Models.filmes;
import com.example.cinema.Repositors.diretorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Arrays;
import java.util.List;

@SpringBootApplication
public class CinemaApplication {

	public static void main(String[] args) {
		SpringApplication.run(CinemaApplication.class, args);
	}

	@Bean
	public CommandLineRunner init(
			@Autowired diretorRepository diretorRepository) {
		return args -> {
			// Criando diretores
			diretores d1 = new diretores();
			d1.setNome("Anderson Silva");

			diretores d2 = new diretores();
			d2.setNome("Ana Paula");

			diretores d3 = new diretores();
			d3.setNome("Julia");
			// Criando filmes
			filmes f1 = new filmes();
			f1.setTitulo("Filme de Ação");
			f1.setDiretores(d1);

			filmes f2 = new filmes();
			f2.setTitulo("Filme de Drama");
			f2.setDiretores(d1);

			filmes f3 = new filmes();
			f3.setTitulo("Comédia Brasileira");
			f3.setDiretores(d2);
			// Associando filmes aos diretores
			d1.setFilmes(Arrays.asList(f1, f2));
			d2.setFilmes(Arrays.asList(f3));

			// Salvando diretores (com filmes por cascade)
			diretorRepository.saveAll(Arrays.asList(d1, d2));

			System.out.println("=== Diretores que começam com 'An' ===");
			List<diretores> diretores = diretorRepository.findByNomeStartingWith("An");
			diretores.forEach(System.out::println);

			System.out.println("=== Diretor com filmes por ID ===");
			diretores diretorComFilmes = diretorRepository.findByIdWithFilmes(d1.getId());
			System.out.println(diretorComFilmes);
		};
	}
}