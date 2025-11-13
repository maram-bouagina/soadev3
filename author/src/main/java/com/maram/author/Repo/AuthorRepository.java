package com.maram.author.Repo; 
 
import org.springframework.data.jpa.repository.JpaRepository; 
import com.maram.author.entities.Author; 
 
public interface AuthorRepository  extends JpaRepository<Author, Long> { 
 
} 