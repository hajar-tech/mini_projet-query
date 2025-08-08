package com.sqlchallenges.sqljpachallenges.controller.moniProjet;

import com.sqlchallenges.sqljpachallenges.model.miniProjet.Book;
import com.sqlchallenges.sqljpachallenges.service.miniProjet.BookService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/books")
public class BookController {

    private final BookService bookService;
    public BookController(BookService bookService){
        this.bookService = bookService;
    }

    //add book
    @PostMapping("/add")
    public Book addBook(@RequestBody Book book){
        return bookService.createBook(book);
    }

    //get all books
    @GetMapping("/all")
    public List<Book> getAllBooks(){
        return bookService.getAllBooks();
    }

    //get By id
    @GetMapping("/{id}")
        public Optional<Book>  getById(@PathVariable Long id){
       return bookService.getById(id);
    }

    //delete book
    @DeleteMapping("/{id}")
    public String deleteBook (@PathVariable Long id){
        return bookService.deleteBookById(id);
    }

    //update book
    @PutMapping("/{id}")
    public String updateBook (@PathVariable Long id , @RequestBody Book book){
        return bookService.updateBook(id , book);
    }
}
