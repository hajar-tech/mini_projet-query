package com.sqlchallenges.sqljpachallenges.model;

import jakarta.persistence.*;

@Entity
public class Employe {

    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    private Long N_E;

    private String Nom_E;
    private String PROF;
    private double SAL ;
    private double COMM;


    @ManyToOne
    @JoinColumn(name = "N_dep")
    private Departement departement;


    public Long getN_E() {
        return N_E;
    }

    public void setN_E(Long n_E) {
        N_E = n_E;
    }

    public String getNom_E() {
        return Nom_E;
    }

    public void setNom_E(String nom_E) {
        Nom_E = nom_E;
    }

    public String getPROF() {
        return PROF;
    }

    public void setPROF(String PROF) {
        this.PROF = PROF;
    }

    public double getSAL() {
        return SAL;
    }

    public void setSAL(double SAL) {
        this.SAL = SAL;
    }

    public double getCOMM() {
        return COMM;
    }

    public void setCOMM(double COMM) {
        this.COMM = COMM;
    }

    public Departement getDepartement() {
        return departement;
    }

    public void setDepartement(Departement departement) {
        this.departement = departement;
    }
}
