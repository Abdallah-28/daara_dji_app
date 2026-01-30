package com.example.daara_dji.controller.web;

import com.example.daara_dji.controller.dto.reponse.ClasseResponseDTO;
import com.example.daara_dji.mapper.ClasseMapper;
import com.example.daara_dji.model.Classe;
import com.example.daara_dji.service.interfaces.ClasseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/classe")
@RequiredArgsConstructor
@Tag(name = "Gestion Classe", description = "Endpoints pour gerer les classes de DAARA DJI")
public class ClasseController {
    private final ClasseService classeService;
    private final ClasseMapper classeMapper;

    @PostMapping
    @Operation(summary = "Creer une nouvelle classe")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ClasseResponseDTO> create(@RequestBody ClasseResponseDTO dto){
        Classe classe = classeMapper.toEntity(dto);
        return ResponseEntity.ok(classeMapper.toResponseDTO(classeService.createClasse(classe)));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Lister une classes a partir de l'ID")
    public ResponseEntity<ClasseResponseDTO> getById(@PathVariable Long id) {
        Classe classe = classeService.getClasseById(id);
        return ResponseEntity.ok(classeMapper.toResponseDTO(classe));
    }

    @GetMapping
    @Operation(summary = "Lister toutes les classes disponibles")
    public ResponseEntity<List<ClasseResponseDTO>> getAll() {
        List<ClasseResponseDTO> classes = classeService.getAllClasse()
                .stream()
                .map(classeMapper::toResponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(classes);
    }

    @PostMapping("/{classeId}/matieres/{matiereId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> associerMatiere(
            @PathVariable Long classeId,
            @PathVariable Long matiereId) {
        classeService.ajouterMatiereClasse(classeId, matiereId);
        return ResponseEntity.ok("Matière associée avec succès à la classe");
    }
}
