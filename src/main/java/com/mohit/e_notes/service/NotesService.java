package com.mohit.e_notes.service;

import com.mohit.e_notes_DTO.NotesDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;


public interface NotesService {


    public Boolean saveNotes(NotesDTO notesDTO , MultipartFile file) throws IOException;
    public List<NotesDTO> getAllNotes();
    public String deleteNotes(Integer id);

}
