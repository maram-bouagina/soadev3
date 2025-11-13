package com.maram.author.service;

import com.maram.author.dto.APIResponseDto;
import com.maram.author.dto.AuthorDto;
import com.maram.author.dto.BookDTO;
import com.maram.author.entities.Author;
import com.maram.author.Repo.AuthorRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
//import org.springframework.web.reactive.function.client.WebClient;

@AllArgsConstructor
@Service
public class AuthorServiceImpl implements AuthorService {

    private AuthorRepository authorRepository;
     //private WebClient webClient;
    private APIClient apiClient;

    @Override
    public APIResponseDto getAuthorById(Long id) {
        Author author = authorRepository.findById(id).get();

        
        /*  BookDTO bookDTO = webClient.get()
          .uri("http://localhost:8081/api/books/" + author.getTitle())
          .retrieve()
          .bodyToMono(BookDTO.class)
          .block();
         
        */BookDTO bookDTO = apiClient.getBookByTitle(author.getTitle());

        AuthorDto authorDto = new AuthorDto(
                author.getId(),
                author.getFirstName(),
                author.getLastName(),
                author.getTitle());

        APIResponseDto apiResponseDto = new APIResponseDto();
        apiResponseDto.setAuthorDto(authorDto);
        apiResponseDto.setBookDto(bookDTO);

        return apiResponseDto;
    }
}