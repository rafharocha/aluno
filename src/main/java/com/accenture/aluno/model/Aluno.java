package com.accenture.aluno.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "aluno")

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Aluno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private Integer idade;

    private String email;
    
}