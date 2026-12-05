package com.college.notes.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.college.notes.Entity.Note;
import com.college.notes.Repository.NoteRepository;

@Repository
public class NoteDAOImpl implements NoteDAO {

    @Autowired
    private NoteRepository repository;

    @Override
    public Note save(Note note) {
        return repository.save(note);
    }

    @Override
    public List<Note> findAll() {
        return repository.findAll();
    }

    @Override
    public Optional<Note> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}