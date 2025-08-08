package com.sqlchallenges.sqljpachallenges.service.miniProjet;

import com.sqlchallenges.sqljpachallenges.model.miniProjet.Author;
import com.sqlchallenges.sqljpachallenges.model.miniProjet.Book;
import com.sqlchallenges.sqljpachallenges.repository.miniProjet.AutherRepo;
import com.sqlchallenges.sqljpachallenges.repository.miniProjet.BookRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    //injecter book_repo
    private final BookRepo bookRepo;
    private final AutherRepo autherRepo;
    public BookService(BookRepo bookRepo , AutherRepo autherRepo){
        this.bookRepo = bookRepo;
        this.autherRepo = autherRepo;
    }

    //add book
    public Book createBook (Book book){


        Author author = autherRepo.findById(book.getAuthor().getId())
                .orElseThrow(()-> new RuntimeException("author not found!"));

        Book bookAdded = new Book();
        bookAdded.setTitle(book.getTitle());
        bookAdded.setIsbn(book.getIsbn());
        bookAdded.setDescription(book.getDescription());
        bookAdded.setDatePublication(book.getDatePublication());
        bookAdded.setGenre(book.getGenre());
        bookAdded.setAuthor(author);
      return bookRepo.save(bookAdded);
    }

    //get all boooks
    public List<Book> getAllBooks(){
        return bookRepo.findAll();
    }

    //get book par id
    public Optional<Book> getById(Long id){
        return bookRepo.findById(id);
    }

    //delete book par id
    public String deleteBookById(Long id){

        Book book = bookRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("no book found with that id !"));

         bookRepo.delete(book);
         return ("book deleted successfully !");
    }

    //update book
    public String updateBook (Long id , Book book){
        Book bookFound = bookRepo.findById(id)
                .orElseThrow(()-> new RuntimeException("no bookfound with that id !"));
        Author author = autherRepo.findById(book.getAuthor().getId())
                        .orElseThrow(()->new RuntimeException("author not found!"));
        bookFound.setTitle(book.getTitle());
        bookFound.setIsbn(book.getIsbn());
        bookFound.setDescription(book.getDescription());
        bookFound.setDatePublication(book.getDatePublication());
        bookFound.setGenre(book.getGenre());
        bookFound.setAuthor(author);

        bookRepo.save(bookFound);

        return ("book updated successfully !");

    }
}
