package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.entity.Library;
import com.klef.fsad.exam.repository.LibraryRepository;

@Service
public class LibraryService {

    @Autowired
    private LibraryRepository repository;

    // Insert
    public Library insertLibrary(Library lib) {
        return repository.save(lib);
    }

    // Delete
    public void deleteLibrary(Long id) {
        repository.deleteById(id);
    }
}