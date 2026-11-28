package com.mohit.e_notes.serviceImpl;

import com.mohit.e_notes.entity.Notes;
import com.mohit.e_notes.repository.NotesReposiotry;
import com.mohit.e_notes.service.NotesService;
import com.mohit.e_notes_DTO.NotesDTO;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.List;


@RequiredArgsConstructor
@Service
public class NotesServiceImpl implements NotesService
{

    private  final NotesReposiotry notesReposiotry;
    private final ModelMapper modelMapper;


    @Override
    public Boolean saveNotes(NotesDTO notesDTO) {

      //validation logic can be added here

     Notes note =    modelMapper.map(notesDTO, Notes.class);
     Notes savedNotes = notesReposiotry.save(note);
       if(!ObjectUtils.isEmpty(savedNotes))
       {
           return true;
       }

           return false;

    }

    @Override
    public List<NotesDTO> getAllNotes() {


        return notesReposiotry.
                findAll().
                stream().
                map(notes -> modelMapper.map(notes, NotesDTO.class)).
                toList();
    }

    @Override
    public String deleteNotes(Integer id) {
           if(notesReposiotry.existsById(id))
           {
               notesReposiotry.deleteById(id);
                return "Notes deleted successfully";
           }

            else {

                return "Notes not found with id: " + id;
           }


      //

    }
}
