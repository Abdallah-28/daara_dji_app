package com.example.daara_dji.service.interfaces;

import com.example.daara_dji.model.Note;

import java.util.List;

public interface NoteService {
    Note saisirNote(Long studentId, Long matiereId, Long enseignantId, Double valeur, String type);
    List<Note> getNotesByStudent(Long studentId);
    Double calculerMoyenneStudent(Long studentId);
}
