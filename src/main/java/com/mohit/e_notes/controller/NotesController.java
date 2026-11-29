package com.mohit.e_notes.controller;

import com.mohit.e_notes.service.NotesService;
import com.mohit.e_notes_DTO.NotesDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Collection;
import java.util.List;

@RestController
@RequestMapping("/api/v1/notes")
@RequiredArgsConstructor
public class NotesController {

private final NotesService notesService;

@PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
public ResponseEntity<?> saveNotes(@RequestPart("notes") NotesDTO notesDTO  ,
                                   @RequestPart(value = "file", required = false) MultipartFile file) throws IOException {



    Boolean savedNotes  =  notesService.saveNotes(notesDTO,file);
    if(savedNotes)
    {
        return ResponseEntity.ok("Notes saved successfully");
    }

    else {
        return new ResponseEntity<>("Notes not saved" , HttpStatus.INTERNAL_SERVER_ERROR) ;
    }

}

@GetMapping()
public ResponseEntity<?> getAllNotes()
{
    List<NotesDTO> notes = notesService.getAllNotes();
    if(CollectionUtils.isEmpty(notes))
    {
        return new ResponseEntity<>("No notes found " , HttpStatus.NO_CONTENT);
    }

    return new ResponseEntity<>(notes , HttpStatus.OK);
}

@DeleteMapping("/{id}")
public ResponseEntity<?> deleteNotes(@PathVariable Integer id)
{
    String response = notesService.deleteNotes(id);
    return ResponseEntity.ok(response);
}


}
