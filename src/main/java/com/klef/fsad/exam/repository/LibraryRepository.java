package com.klef.fsad.exam.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klef.fsad.exam.entity.Library;

public interface LibraryRepository extends JpaRepository<Library, Long> {

}