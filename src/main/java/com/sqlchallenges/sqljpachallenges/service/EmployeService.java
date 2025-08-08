package com.sqlchallenges.sqljpachallenges.service;


import com.sqlchallenges.sqljpachallenges.model.Employe;
import com.sqlchallenges.sqljpachallenges.repository.EmployeRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeService {

    private final EmployeRepo employeRepo;
    public EmployeService(EmployeRepo employeRepo){
        this.employeRepo = employeRepo;
    }

    public List<String> getAllEmployesCommission (){
        return employeRepo.getEmployesWithCommission();
    }
}
