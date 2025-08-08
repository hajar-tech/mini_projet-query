package com.sqlchallenges.sqljpachallenges.repository.miniProjet;

import com.sqlchallenges.sqljpachallenges.model.miniProjet.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AutherRepo extends JpaRepository<Author , Long> {

    @Query("select a from Author a where a.prenom like concat(:caracter , '%') ")
    List<Author> searchAuthorByCaracter (@Param("caracter") String caracter);
}
