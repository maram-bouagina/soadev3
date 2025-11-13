package com.maram.book.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.maram.book.Repo.BookRepo;
import com.maram.book.dto.BookDTO;
import com.maram.book.entities.Book;

@Service 
public class BookServiceImp implements BookService { 
    @Autowired 
    BookRepo bookRepository; 
 
    @Override 
    public BookDTO getBookByTitle(String title) { 
        Book liv = bookRepository.findByTitle(title); 
        BookDTO bookDto = new BookDTO( 
                liv.getId(), 
                liv.getTitle(), 
                liv.getGenre() 
        ); 
        return bookDto; 
    } 
}