package com.example.daara_dji.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Enseignant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String specialite;
    private String telephone;

    // Lien avec le compte utilisateur (Login/Password/Role)
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private User user;

    // La matiere de l'enseignant
    @ManyToOne
    @JoinColumn(name = "matiere_id")
    private Matiere matierePrincipale;

    // Classe affectes
    @ManyToMany
    @JoinTable(
            name = "enseignant_classes",
            joinColumns = @JoinColumn(name = "enseignant_id"),
            inverseJoinColumns = @JoinColumn(name = "classe_id")
    )
    private List<Classe> classes;
}
