package com.maram.book.controller;

import com.maram.book.config.Configuration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.maram.book.dto.BookDTO;
import com.maram.book.service.BookService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private BookService livreService;


    @Value("${build.version}")
    private String buildVersion;

    @Autowired
    Configuration configuration;

    public BookController(BookService livreService) {
        this.livreService = livreService;
    }



    @GetMapping("{title}")
    public ResponseEntity<BookDTO> getBookByTitle(@PathVariable("title") String titre) {
        return new ResponseEntity<BookDTO>(
                livreService.getBookByTitle(titre),
                HttpStatus.OK);
    }
    @GetMapping("/version")
    public ResponseEntity<String> version()
    {
        return
                ResponseEntity.status(HttpStatus.OK).body(buildVersion);
    }

    @GetMapping("/creator")
    public  ResponseEntity<String> retrieveAuthorInfo() {
        return
                ResponseEntity.status(HttpStatus.OK)
                        .body(configuration.getName()+" "+configuration.getEmail() );
    }


}
