package com.mohit.e_notes.repository;

import com.mohit.e_notes.entity.FileDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface FileDetailsRepository extends JpaRepository<FileDetails, UUID> {
}
