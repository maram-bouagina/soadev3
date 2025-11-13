package com.maram.book.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.maram.book.entities.Book;

public interface BookRepo extends JpaRepository<Book, Long> { 
   Book findByTitle(String titre);
} 
