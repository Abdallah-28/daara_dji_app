package com.example.daara_dji.controller.web;

import com.example.daara_dji.model.Note;
import com.example.daara_dji.service.interfaces.NoteService;
import com.example.daara_dji.controller.dto.request.NoteRequestDTO;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notes")
@RequiredArgsConstructor
@Tag(name = "Gestion Notes", description = "Endpoints pour gerer les notes de DAARA DJI")
public class NoteController {
    private final NoteService noteService;
    @PostMapping("/saisir")
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN')")
    public ResponseEntity<Note> addNote(@RequestBody NoteRequestDTO dto) {
        return ResponseEntity.ok(noteService.saisirNote(
                dto.getStudentId(), dto.getMatiereId(),
                dto.getEnseignantId(), dto.getValeur(), dto.getType()
        ));
    }

    @GetMapping("/moyenne/{studentId}")
    public ResponseEntity<Double> getMoyenne(@PathVariable Long studentId) {
        return ResponseEntity.ok(noteService.calculerMoyenneStudent(studentId));
    }
}
