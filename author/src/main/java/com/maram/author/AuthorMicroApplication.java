package com.maram.author;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.web.reactive.function.client.WebClient;

import com.maram.author.Repo.AuthorRepository;
import com.maram.author.entities.Author;


@EnableFeignClients
@SpringBootApplication
public class AuthorMicroApplication {

	public static void main(String[] args) {
		SpringApplication.run(AuthorMicroApplication.class, args);
	}
	@Bean 
CommandLineRunner commandLineRunner(AuthorRepository authorRepository) { 
    return args -> { 
        authorRepository.save(Author.builder() 
                        .firstName("Maram") 
                        .lastName("Bouagina") 
						.title("great big beautiful life")
                        .build()); 
        
    }; 
} 
@Bean 
public WebClient webClient(){ 
return WebClient.builder().build(); 
} 

}
