package com.sqlchallenges.sqljpachallenges.service.miniProjet;

import com.sqlchallenges.sqljpachallenges.model.miniProjet.Author;
import com.sqlchallenges.sqljpachallenges.repository.miniProjet.AutherRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AuthorService {

    private final AutherRepo autherRepo;
    public AuthorService(AutherRepo autherRepo){
        this.autherRepo = autherRepo;
    }

    public Author addAuthor(Author author){
        return autherRepo.save(author);
    }

    public List<Author> getAllAuthor (){
        return autherRepo.findAll();
    }

    public Optional<Author> getAuthorById(Long id){
        return autherRepo.findById(id);
    }
}
