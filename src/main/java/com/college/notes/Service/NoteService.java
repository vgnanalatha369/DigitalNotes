package com.college.notes.Service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.college.notes.DAO.NoteDAO;
import com.college.notes.Entity.Note;

@Service
public class NoteService {

    @Autowired
    private NoteDAO dao;

    public Note createNote(Note note) {

        note.setNoteId(null);
        note.setCreatedDate(LocalDate.now());
        note.setLastUpdatedDate(LocalDate.now());

        if (note.getIsPinned() == null) {
            note.setIsPinned(false);
        }

        return dao.save(note);
    }

    public List<Note> getAllNotes() {
        return dao.findAll();
    }

    public Note getNoteById(Long id) {

        return dao.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Note not found"));
    }

    public Note updateNote(Long id, Note note) {

        Note existingNote = getNoteById(id);

        existingNote.setTitle(note.getTitle());
        existingNote.setContent(note.getContent());
        existingNote.setCategory(note.getCategory());
        existingNote.setPriority(note.getPriority());
        existingNote.setIsPinned(note.getIsPinned() != null
                ? note.getIsPinned() : false);

        existingNote.setLastUpdatedDate(LocalDate.now());

        return dao.save(existingNote);
    }

    public String deleteNote(Long id) {

        getNoteById(id);

        dao.deleteById(id);

        return "Note deleted successfully";
    }
}