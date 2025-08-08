package com.sqlchallenges.sqljpachallenges.repository.miniProjet;

import com.sqlchallenges.sqljpachallenges.model.miniProjet.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface BookRepo extends JpaRepository<Book , Long> {

    @Query("select b from Book  b where b.title like concat('%' ,:word ,'%') or b.description like concat('%' ,:word ,'%') ")
    List<Book> searchBooksByWord (@Param("world") String world);

    @Query("select b from Book b where b.datePublication between :dateMax and :dateMin")
    List<Book> searchBooksByDateMinAndMax(@Param("dateMax") Date dateMax , @Param("dateMin") Date dateMin );

    @Query("select b from Book b order by b.datePublication desc ")
    List<Book> displayBookByDatePublicationDesc ();

    @Query("select count(b.id) from Book  b")
    int getBookNumber();

    @Query("select b from Book b where b.title not like '%Test%' ")
    List<Book> getBookWithNoTestInTitle();

    @Query("select b from Book b order by b.datePublication desc limit 5")
    List<Book> getLastFiveBooks();

    @Query("select distinct b.genre from Book b ")
    List<String> getDistinctGenreBook();






}
