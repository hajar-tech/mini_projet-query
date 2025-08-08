package com.sqlchallenges.sqljpachallenges.controller.moniProjet;

import com.sqlchallenges.sqljpachallenges.model.miniProjet.Author;
import com.sqlchallenges.sqljpachallenges.service.miniProjet.AuthorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/authors")
public class AuthorController {

    private final AuthorService authorService;
    public AuthorController(AuthorService authorService){
        this.authorService = authorService;
    }

    //add author

    @PostMapping("/add")
    public Author addAuthor(@RequestBody Author author){
        return authorService.addAuthor(author);
    }

    @GetMapping("/all")
    public List<Author> getAllAuthors(){
        return authorService.getAllAuthor();
    }

    @GetMapping("/{id}")
    public Optional<Author> getAuthorById (@PathVariable Long id){
     return    authorService.getAuthorById(id);
    }
}
