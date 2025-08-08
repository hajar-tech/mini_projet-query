package com.sqlchallenges.sqljpachallenges.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Departement {
    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    private Long  N_dep;

    private  String Nom_dep;

    private String VILLE;

    @OneToMany(mappedBy = "departement")
    private List<Employe> employes;

    public Long getN_dep() {
        return N_dep;
    }

    public void setN_dep(Long n_dep) {
        N_dep = n_dep;
    }

    public String getNom_dep() {
        return Nom_dep;
    }

    public void setNom_dep(String nom_dep) {
        Nom_dep = nom_dep;
    }

    public String getVILLE() {
        return VILLE;
    }

    public void setVILLE(String VILLE) {
        this.VILLE = VILLE;
    }

    public List<Employe> getEmployes() {
        return employes;
    }

    public void setEmployes(List<Employe> employes) {
        this.employes = employes;
    }
}
