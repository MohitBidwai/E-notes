package com.mohit.e_notes_DTO;

import com.mohit.e_notes.entity.BaseModel;
import com.mohit.e_notes.entity.Category;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.mohit.e_notes_DTO.CategoryDTO;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NotesDTO {




        private Integer id;
        //private Integer userId;
        private String title;
        private String description;
        private Date createdOn;
        private Integer updatedBy;
        private Date updatedOn;
        private CategoryDTO category;


     @Data
     @AllArgsConstructor
     @NoArgsConstructor
    public static class CategoryDTO {
          private Integer id;
          private String name;
    }



}
