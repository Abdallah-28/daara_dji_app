package com.example.daara_dji.controller.web;

import com.example.daara_dji.model.Matiere;
import com.example.daara_dji.service.interfaces.MatiereService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/matieres")
@RequiredArgsConstructor
@Tag(name = "Gestion Matiere", description = "Endpoints pour gerer les Matiere de DAARA DJI")
public class MatiereController {
    private final MatiereService matiereService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN")
    public ResponseEntity<Matiere> create(@RequestBody Matiere matiere) {
        return ResponseEntity.ok(matiereService.saveMatiere(matiere));
    }

    @GetMapping
    public ResponseEntity<List<Matiere>> getAll() {
        return ResponseEntity.ok(matiereService.getAllMatieres());
    }
}
