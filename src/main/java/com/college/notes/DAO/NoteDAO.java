package com.college.notes.DAO;

import java.util.List;
import java.util.Optional;

import com.college.notes.Entity.Note;

public interface NoteDAO {

    Note save(Note note);

    List<Note> findAll();

    Optional<Note> findById(Long id);

    void deleteById(Long id);
}