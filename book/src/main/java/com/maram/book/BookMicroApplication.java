package com.maram.book;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.maram.book.Repo.BookRepo;
import com.maram.book.entities.Book;

@SpringBootApplication
public class BookMicroApplication {

	public static void main(String[] args) {
		SpringApplication.run(BookMicroApplication.class, args);
	}
	
	@Bean 
CommandLineRunner commandLineRunner(BookRepo bookRepo) { 
        return args -> { 
            bookRepo.save(Book.builder() 
                    .title("good girl, bad blood") 
                    .genre("thriller") 
                    .build()); 
            bookRepo.save(Book.builder() 
                    .title("great big beautiful life") 
                    .genre("romance") 
                    .build()); 
        }; 
} 

}
