package com.example.atividade2ac1;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.atividade2ac1.models.Diretor;
import com.example.atividade2ac1.models.Filmes;
import com.example.atividade2ac1.repositories.DiretorRepository;
import com.example.atividade2ac1.repositories.FilmesRepository;

@SpringBootApplication
public class Atividade2ac1Application {
	@Bean

	public CommandLineRunner init(
		@Autowired FilmesRepository filmesRepository, @Autowired DiretorRepository diretorRepository){
			return args -> {
				System.out.println("Inserindo Diretores");
				Diretor d1 = new Diretor(null, "Tarantino", null);
				Diretor d2 = new Diretor(null, "George Lucas", null);
				Diretor d3 = new Diretor(null, "Guilhermo", null);

				d1 = diretorRepository.save(d1);
				d2 = diretorRepository.save(d2);
				d3 = diretorRepository.save(d3);

				System.out.println("Inserindo Filmes");
				Filmes f1 = new Filmes(null, "Pulp fiction", 300, d1);
				Filmes f2 = new Filmes(null, "Star wars 2", 250, d2);
				Filmes f3 = new Filmes(null, "Star wars 4", 100, d2);
				Filmes f4 = new Filmes(null, "Labirinto de fauno", 400, d3);

				f1 = filmesRepository.save(f1);
				f2 = filmesRepository.save(f2);
				f3 = filmesRepository.save(f3);
				f4 = filmesRepository.save(f4);



				List<Filmes> filmes = filmesRepository.findByDuracaoGreaterThan(200);
				System.out.println("Filmes com duração maior que 200");
				filmes.stream().map(Filmes::getDuracao).forEach(System.out::println);

				List<Filmes> filmes1 = filmesRepository.findByDuracaoLessThanEqual(250);
				System.out.println("Filmes com duração menor ou igual a 250");
				filmes1.stream().map(Filmes::getDuracao).forEach(System.out::println);

				List<Filmes> filmes2 = filmesRepository.findByTituloStartingWith("Star");
				System.out.println("Filmes que começam com a palavra Star");
				filmes2.stream().map(Filmes::getTitulo).forEach(System.out::println);

				List<Diretor> diretor = diretorRepository.findByNomeLike("G%");
				System.out.println("Diretores que começam com a letra g");
				diretor.stream().map(Diretor::getNome).forEach(System.out::println);

				
			};
		}

	public static void main(String[] args) {
		SpringApplication.run(Atividade2ac1Application.class, args);
	}

}
