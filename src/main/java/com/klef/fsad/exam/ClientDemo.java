package com.klef.fsad.exam;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.klef.fsad.exam.entity.Library;
import com.klef.fsad.exam.service.LibraryService;

@SpringBootApplication
public class ClientDemo implements CommandLineRunner {

    @Autowired
    private LibraryService service;

    public static void main(String[] args) {
        SpringApplication.run(ClientDemo.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        Library lib = new Library();

        lib.setName("Spring Boot Guide");
        lib.setDescription("Spring Boot Programming");
        lib.setDate(new Date());
        lib.setStatus("Available");

        service.insertLibrary(lib);

        service.deleteLibrary(1L);

        System.out.println("Insert and Delete Operations Completed");
    }
}