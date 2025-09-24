package com.example.cinema.Repositors;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.cinema.Models.diretores;

public interface diretorRepository extends JpaRepository <diretores, Integer> {

    List<diretores> findByNomeStartingWith(String nome);
@Query("SELECT d FROM Diretor d LEFT JOIN FETCH d.filmes WHERE d.id = :id")
    diretores findByIdWithFilmes(Integer id);
} 

