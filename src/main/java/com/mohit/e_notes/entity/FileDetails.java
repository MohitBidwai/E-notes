package com.mohit.e_notes.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class FileDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String fileName;  // orignal file name

    private String filePath;

    private String fileType;

    private String storedFileName; //

    private Long fileSize;

    @ManyToOne
    @JoinColumn(name = "notes_id")
    private Notes notes;


}
