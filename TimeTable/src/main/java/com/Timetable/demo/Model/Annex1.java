package com.Timetable.demo.Model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "annex1")
public class Annex1 {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "capacite_cours")
    private int capaciteCours;

    @Column(name = "capacite_td")
    private int capaciteTd;

    @Column(name = "capacite_tp")
    private int capaciteTp;

    @Column(name = "nbrgrp_cours")
    private int nbrgrpCours;

    @Column(name = "nbrgrp_td")
    private int nbrgrpTd;

    @Column(name = "nbrgrp_tp")
    private int nbrgrpTp;
    
    

    // ✅ RELATION AVEC CLASSYEAR
    @OneToOne
    @JoinColumn(name = "classyear_id", unique = true)
 // @JsonManagedReference
 // @JsonBackReference
  @JsonIgnoreProperties("annex1")

    private Classyear classyear;
    // ✅ Nouveau champ
    @Column(name = "nombre_etudiants")
    private int nombreEtudiants;
    public Annex1() {}

    // Getters & Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getCapaciteCours() {
        return capaciteCours;
    }

    public void setCapaciteCours(int capaciteCours) {
        this.capaciteCours = capaciteCours;
    }

    public int getCapaciteTd() {
        return capaciteTd;
    }

    public void setCapaciteTd(int capaciteTd) {
        this.capaciteTd = capaciteTd;
    }

    public int getCapaciteTp() {
        return capaciteTp;
    }

    public void setCapaciteTp(int capaciteTp) {
        this.capaciteTp = capaciteTp;
    }

    public int getNbrgrpCours() {
        return nbrgrpCours;
    }

    public void setNbrgrpCours(int nbrgrpCours) {
        this.nbrgrpCours = nbrgrpCours;
    }

    public int getNbrgrpTd() {
        return nbrgrpTd;
    }

    public void setNbrgrpTd(int nbrgrpTd) {
        this.nbrgrpTd = nbrgrpTd;
    }

    public int getNbrgrpTp() {
        return nbrgrpTp;
    }

    public void setNbrgrpTp(int nbrgrpTp) {
        this.nbrgrpTp = nbrgrpTp;
    }

    public Classyear getClassyear() {
        return classyear;
    }

    public void setClassyear(Classyear classyear) {
        this.classyear = classyear;
    }
    public int getNombreEtudiants() {
        return nombreEtudiants;
    }

    public void setNombreEtudiants(int nombreEtudiants) {
        this.nombreEtudiants = nombreEtudiants;
    }
}
