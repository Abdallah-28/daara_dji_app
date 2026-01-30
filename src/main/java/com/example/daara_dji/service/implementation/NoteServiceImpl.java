package com.example.daara_dji.service.implementation;

import com.example.daara_dji.model.Enseignant;
import com.example.daara_dji.model.Matiere;
import com.example.daara_dji.model.Note;
import com.example.daara_dji.model.Student;
import com.example.daara_dji.repository.EnseignantRepository;
import com.example.daara_dji.repository.MatiereRepository;
import com.example.daara_dji.repository.NoteRepository;
import com.example.daara_dji.repository.StudentRepository;
import com.example.daara_dji.service.interfaces.NoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NoteServiceImpl implements NoteService {

    private final NoteRepository noteRepository;
    private final StudentRepository studentRepository;
    private final MatiereRepository matiereRepository;
    private final EnseignantRepository enseignantRepository;

    @Override
    @Transactional
    public Note saisirNote(Long studentId, Long matiereId, Long enseignantId, Double valeur, String type) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Étudiant introuvable"));
        Matiere matiere = matiereRepository.findById(matiereId)
                .orElseThrow(() -> new RuntimeException("Matière introuvable"));
        Enseignant enseignant = enseignantRepository.findById(enseignantId)
                .orElseThrow(() -> new RuntimeException("Enseignant introuvable"));

        Note note = Note.builder()
                .valeur(valeur)
                .typeEvaluation(type)
                .dateSaisie(LocalDateTime.now())
                .student(student)
                .matiere(matiere)
                .enseignant(enseignant)
                .build();

        return noteRepository.save(note);
    }

    @Override
    public List<Note> getNotesByStudent(Long studentId) {
        return noteRepository.findAll();
    }

    @Override
    public Double calculerMoyenneStudent(Long studentId) {
        List<Note> notes = noteRepository.findByStudentId(studentId);
        if (notes.isEmpty()) return 0.0;

        double sommePoints = 0.0;
        int sommeCoefficients = 0;

        for (Note note : notes) {
            int coeff = note.getMatiere().getCoef();
            sommePoints += note.getValeur() * coeff;
            sommeCoefficients += coeff;
        }

        return (sommeCoefficients == 0) ? 0.0 : sommePoints / sommeCoefficients;
    }
}
