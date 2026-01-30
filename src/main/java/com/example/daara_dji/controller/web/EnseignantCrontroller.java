package com.example.daara_dji.controller.web;

import com.example.daara_dji.controller.dto.request.EnseignantRequestDTO;
import com.example.daara_dji.model.Enseignant;
import com.example.daara_dji.model.Matiere;
import com.example.daara_dji.model.User;
import com.example.daara_dji.service.interfaces.EnseignantService;
import com.example.daara_dji.service.interfaces.MatiereService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/enseignants")
@RequiredArgsConstructor
@Tag(name = "Gestion Enseignants", description = "Endpoints pour gerer les enseignants de DAARA DJI")
public class EnseignantCrontroller {
    private final EnseignantService enseignantService;
    private final MatiereService matiereService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Enseignant> create(@RequestBody EnseignantRequestDTO dto) {
        User user = new User();
        user.setNom(dto.getNom());
        user.setPrenom(dto.getPrenom());
        user.setEmail(dto.getEmail());

        Enseignant enseignant = new Enseignant();
        enseignant.setTelephone(dto.getTelephone());
        enseignant.setSpecialite(dto.getSpecialite());
        enseignant.setUser(user);

        if (dto.getMatierePrincipaleId() != null) {
            Matiere m = matiereService.getMatiereById(dto.getMatierePrincipaleId());
            enseignant.setMatierePrincipale(m);
        }

        return ResponseEntity.ok(enseignantService.createEnseignant(enseignant, dto.getPassword()));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    public ResponseEntity<List<Enseignant>> getAll() {
        return ResponseEntity.ok(enseignantService.getAllEnseignants());
    }

    @GetMapping("/mon-profil")
    @PreAuthorize("hasRole('TEACHER')")
    public ResponseEntity<Enseignant> getMyProfile(Principal principal) {
        // principal.getName() nous donne l'email de l'enseignant connecté via son JWT
        return ResponseEntity.ok(enseignantService.getEnseignantByEmail(principal.getName()));
    }
}
