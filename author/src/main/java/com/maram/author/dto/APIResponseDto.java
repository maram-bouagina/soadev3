package com.maram.author.dto;
 
import lombok.AllArgsConstructor; 
import lombok.Data; 
import lombok.NoArgsConstructor; 
@Data 
@NoArgsConstructor 
@AllArgsConstructor 
public class APIResponseDto { 
private AuthorDto authorDto; 
private BookDTO bookDto; 
} 