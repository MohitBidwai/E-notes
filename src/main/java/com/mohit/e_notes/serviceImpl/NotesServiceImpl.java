package com.mohit.e_notes.serviceImpl;

import com.mohit.e_notes.entity.FileDetails;
import com.mohit.e_notes.entity.Notes;
import com.mohit.e_notes.exception.ImproperFileFormatException;
import com.mohit.e_notes.repository.FileDetailsRepository;
import com.mohit.e_notes.repository.NotesReposiotry;
import com.mohit.e_notes.service.NotesService;
import com.mohit.e_notes_DTO.NotesDTO;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;


@RequiredArgsConstructor
@Service
public class NotesServiceImpl implements NotesService
{

    private  final NotesReposiotry notesReposiotry;
    private final ModelMapper modelMapper;
    private final FileDetailsRepository fileDetailsRepository;


    @Override
    @Transactional
    public Boolean saveNotes(NotesDTO notesDTO , MultipartFile file) {

      //validation logic can be added here
      FileDetails fileDetails = saveFileDetails(file);

     Notes note =    modelMapper.map(notesDTO, Notes.class);


     Notes savedNotes = notesReposiotry.save(note);

     if(fileDetails!=null)
     {
         fileDetails.setNotes(savedNotes);

         fileDetailsRepository.save(fileDetails);
     }
     
           return true;


    }

    private FileDetails saveFileDetails(MultipartFile file) {

       if(!file.isEmpty())
       {

           String storedFileName =  uniqueFileNameGenerator(file.getContentType());
           FileDetails fileDetails = new FileDetails();
           fileDetails.setFileName(file.getOriginalFilename());
           fileDetails.setFileSize(file.getSize());
           fileDetails.setFileType(file.getContentType());
           fileDetails.setStoredFileName(storedFileName);

           return fileDetails;

       }
        return null;
    }

    private String uniqueFileNameGenerator(@Nullable String contentType) {

        if(contentType!=null && contentType.equalsIgnoreCase("application/pdf"))
        {
            return UUID.randomUUID()+".pdf";
        }

        else if(contentType!=null && contentType.equalsIgnoreCase("application/msword"))
        {
            return UUID.randomUUID()+".doc";
        }


        else if(contentType!=null && contentType.equalsIgnoreCase("image/jpeg"))
        {
            return UUID.randomUUID()+".JPG";
        }

        else
        {
            throw  new ImproperFileFormatException( "Improper File Format");
        }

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
