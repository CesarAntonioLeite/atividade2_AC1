package com.example.atividade2ac1.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.atividade2ac1.models.Filmes;

public interface FilmesRepository extends JpaRepository<Filmes, Long>{

    List<Filmes>findByDuracaoGreaterThan(Integer duracao);

    List<Filmes>findByDuracaoLessThanEqual(Integer duracao);
    
    List<Filmes>findByTituloStartingWith(String titulo);
    
}
