package com.example.daara_dji.repository;

import com.example.daara_dji.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByNumEtudiant(String numEtudiant);
    Optional<Student> findByEmail(String email);
}
