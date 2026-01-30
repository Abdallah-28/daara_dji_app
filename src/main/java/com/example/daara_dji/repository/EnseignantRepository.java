package com.example.daara_dji.repository;

import com.example.daara_dji.model.Enseignant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EnseignantRepository extends JpaRepository<Enseignant, Long> {
    Optional<Enseignant> findByUserEmail(String email);
}
