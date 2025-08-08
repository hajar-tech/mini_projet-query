package com.sqlchallenges.sqljpachallenges.repository;

import com.sqlchallenges.sqljpachallenges.model.Employe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeRepo extends JpaRepository<Employe , Long> {

    @Query("select e.Nom_E from Employe e where e.COMM IS NOT null")
    List<String> getEmployesWithCommission ();

    @Query("select e.Nom_E  from Employe e where e.SAL > 3000 and e.PROF is not null")
    List<String> getEmplSalAndProf ();
//question 1
    @Query("select e.Nom_E  from Employe e where (e.SAL > 3000 and e.PROF = :profession) or e.COMM is not null")
    List<String> getEmplSalAndProfAndComm (@Param("profession") String profession);
//QUESTION 2
    @Query("select e.Nom_E from  Employe e where e.PROF is null ")
    List<String> getEmployeWithNoProf ();
//QUESTION 3
    @Query("select e from  Employe e where e.Nom_E LIKE concat (:cara, '%') ")
    List<Employe> findByCaractere(@Param("cara") char cara);


   @Query("select e from Employe  e where e.Nom_E like '?%' ")
     List<Employe> getEmpByCaractere(char caractere);

//Question 4
    @Query("select e from Employe e where e.SAL between :somme1 and :somme2")
    List<Employe> findByPrice (@Param("somme1") Double somme1 , @Param("somme2") Double somme2);

//Question 5
    @Query("select count(e.N_E) from Employe e")
    int coutEmpNumber ();

//Question 6
    @Query("select distinct e.PROF from Employe e ")
    List<String> getDistinctProfession();

//Question 7
    @Query("select e.PROF from Employe e group by e.PROF having count(e.N_E)>=2 ")
    List<String> grtProfessionByEmpNumber ();

//Question 8
    @Query("select e from Employe e where e.PROF in(\"DEVELOPER\" , \"SALESMAN\" , \"ANALYST\" ) "  )
    List<Employe> getEmployeByProfession ();

//Question 9
    @Query("select e from Employe e where e.COMM is null")
    List<Employe> getEmployeWithNoCommission();

//Question 10
    @Query("select e from Employe  e order by e.SAL desc limit 5")
    List<Employe> getEmpwithMaxFiveSalary ();

//Question 11
  @Query("select  e.departement.N_dep , count(e.N_E) from Employe e group by e.departement.N_dep order by count(e.N_E)")
  List<Object[]> getNombreEmployesParDepartement();

//Question 12
@Query("select sum(e.SAL) from Employe e  ")
 double calculerSumSalaire ();

//Question 13
@Query("select e.PROF , avg(e.SAL) from Employe e group by e.PROF")
    List<Object[]> getSlaireMoyenneParProfession();

    //Question 14
  @Query("select max(e.SAL) from Employe e")
    double getMaxSalaire();

    //Question 15
    @Query("select min(e.SAL) from Employe e")
    double getMinSalaire();
}
