package com.college.notes.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.college.notes.Entity.Note;

public interface NoteRepository extends JpaRepository<Note, Long> {

}