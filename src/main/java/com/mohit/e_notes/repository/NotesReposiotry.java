package com.mohit.e_notes.repository;

import com.mohit.e_notes.entity.Notes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NotesReposiotry  extends JpaRepository<Notes, Integer> {


}
