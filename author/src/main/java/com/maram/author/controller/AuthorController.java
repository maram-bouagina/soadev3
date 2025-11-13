package com.maram.author.controller;


import com.maram.author.dto.APIResponseDto;

import com.maram.author.service.AuthorService; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.ResponseEntity; 
import org.springframework.web.bind.annotation.GetMapping; 
import org.springframework.web.bind.annotation.PathVariable; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RestController; 
import lombok.AllArgsConstructor; 
 
@RestController 
@RequestMapping("/api/authors") 
@AllArgsConstructor 
public class AuthorController { 
 
    private AuthorService authorsService; 
 
    @GetMapping("{id}") 
    public ResponseEntity<APIResponseDto> getAuthorById(@PathVariable("id") 
    Long id ) 
    { 
        return  new ResponseEntity<APIResponseDto>(authorsService.getAuthorById(id), HttpStatus.OK); 
    }
} 
