package com.maram.author.service;

import org.springframework.cloud.openfeign.FeignClient; 
import org.springframework.web.bind.annotation.GetMapping; 
import org.springframework.web.bind.annotation.PathVariable;

import com.maram.author.dto.BookDTO; 
//@FeignClient(url = "http://localhost:8081", value = "BOOK") 
@FeignClient( value = "BOOK") 
public interface APIClient { 
    @GetMapping("api/books/{title}") 
    BookDTO getBookByTitle(@PathVariable("title") String title); 
} 