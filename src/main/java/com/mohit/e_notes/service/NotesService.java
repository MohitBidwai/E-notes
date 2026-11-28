package com.mohit.e_notes.service;

import com.mohit.e_notes_DTO.NotesDTO;
import org.springframework.stereotype.Service;

import java.util.List;


public interface NotesService {


    public Boolean saveNotes(NotesDTO notesDTO);
    public List<NotesDTO> getAllNotes();
    public String deleteNotes(Integer id);

}
