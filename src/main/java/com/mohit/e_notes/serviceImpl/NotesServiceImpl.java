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
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;


@RequiredArgsConstructor
@Service
public class NotesServiceImpl implements NotesService
{

    private  final NotesReposiotry notesReposiotry;
    private final ModelMapper modelMapper;
    private final FileDetailsRepository fileDetailsRepository;

    @Value("${file.upload-dir}")
    private String uploadDir;


    @Override
    @Transactional
    public Boolean saveNotes(NotesDTO notesDTO , MultipartFile file) throws IOException {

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

    private FileDetails saveFileDetails(MultipartFile file) throws IOException {


        /*
        Used metadata to store in mysql and file upload are done in local storage to modify this code need to create
        file upload service  */

       if(file == null || file.isEmpty()  )
       {
          return null;
       }


           String storedFileName =  uniqueFileNameGenerator(file.getContentType());
           Path uploadPath = Paths.get(uploadDir); // this point to our uploaded folder part
           Files.createDirectories(uploadPath); // this creates a directory if not present
           Path fileDestination =   uploadPath.resolve(storedFileName); // this gives the file destination
           Files.copy(file.getInputStream(),fileDestination); // actual file is uploaded here

           FileDetails fileDetails = new FileDetails();
           fileDetails.setFileName(file.getOriginalFilename());
           fileDetails.setFileSize(file.getSize());
           fileDetails.setFileType(file.getContentType());
           fileDetails.setStoredFileName(storedFileName);
           //store file path to db
           fileDetails.setFilePath(fileDestination.toAbsolutePath().toString());

           return fileDetails;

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
            return UUID.randomUUID()+".jpg";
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
