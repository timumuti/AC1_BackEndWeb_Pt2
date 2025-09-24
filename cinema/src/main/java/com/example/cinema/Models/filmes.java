package com.example.cinema.Models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;


@Entity  
@Data   
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class filmes {
    @Id  //primaryKey
    @GeneratedValue (strategy = GenerationType.IDENTITY)  // vai transforma minha chave primaria em auto incrementativo
    private Long id;
    @Column(length = 100, nullable = false)  // para limitar a 200 caracteres o nome e tambem não aceitar nulos
    private String titulo;
    @Column(nullable = false)      // carga horaria não pode ser nula, @COLUMN não é obrigatorio, mas se quiser colocar --
    private Integer duracao; 

   @ManyToOne
    @JoinColumn(name = "diretores_id")
    @ToString.Exclude
    private diretores diretores;

}

    