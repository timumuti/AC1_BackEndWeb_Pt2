package com.example.cinema.Models;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data    // coloca todas os constructor e gets e sets
@NoArgsConstructor  //cria o construtor vazio
@AllArgsConstructor // cria construtores com 3 argmentos
@Builder  // ajuda para não dar sobrecarga nos atributos
public class diretores {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     private Integer id;
    private String nome;
 
    @OneToMany(mappedBy = "diretores",
                   fetch = FetchType.EAGER)
    private List<diretores> cursos;

    public void setFilmes(List<filmes> asList) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setFilmes'");
    }

  
}