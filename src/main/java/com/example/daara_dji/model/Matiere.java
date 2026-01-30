package com.example.daara_dji.model;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "matieres")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Matiere {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @Column(unique = true, nullable = false)
    private String nom;

    private int coef;

    private String description;
}
