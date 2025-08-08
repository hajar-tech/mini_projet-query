package com.sqlchallenges.sqljpachallenges.repository;

import com.sqlchallenges.sqljpachallenges.model.Departement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartementRepo extends JpaRepository<Departement , Long> {
}
