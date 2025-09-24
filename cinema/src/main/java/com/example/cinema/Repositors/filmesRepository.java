package com.example.cinema.Repositors;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.cinema.Models.filmes;

public interface filmesRepository extends JpaRepository <filmes, Long> {

    List<filmes> findByduracaoGraetterThanEqual(Integer duracao);
    List<filmes> findByduracaoLessThanEqual(Integer duracao);
    List<filmes> findBytituloStaringWith(String titulo);
} 

