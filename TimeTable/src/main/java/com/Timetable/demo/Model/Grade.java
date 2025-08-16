package com.Timetable.demo.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "grades")
public class Grade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "gradeName")
    private String gradeName;

    @Column(name = "heuresRequises")
    private int heuresRequises;

    @Column(name = "limiteHeuresSupplementaires")
    private double limiteHeuresSupplementaires;

    @Column(name = "prixHeuresSupplementaires")
    private double prixHeuresSupplementaires;

    @Column(name = "tauxConversionTD")
    private double tauxConversionTD;

    @Column(name = "tauxConversionTP")
    private double tauxConversionTP;

    @Column(name = "tauxConversionCours")
    private double tauxConversionCours;

    public Grade() {
    }

    public Grade(Long id, String gradeName, int heuresRequises,
                 double limiteHeuresSupplementaires,
                 double tauxConversionTD, double tauxConversionTP, double tauxConversionCours) {
        this.id = id;
        this.gradeName = gradeName;
        this.heuresRequises = heuresRequises;
        this.limiteHeuresSupplementaires = limiteHeuresSupplementaires;
        this.tauxConversionTD = tauxConversionTD;
        this.tauxConversionTP = tauxConversionTP;
        this.tauxConversionCours = tauxConversionCours;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getGradeName() {
        return gradeName;
    }

    public void setGradeName(String gradeName) {
        this.gradeName = gradeName;
    }

    public int getHeuresRequises() {
        return heuresRequises;
    }

    public void setHeuresRequises(int heuresRequises) {
        this.heuresRequises = heuresRequises;
    }

    public double getLimiteHeuresSupplementaires() {
        return limiteHeuresSupplementaires;
    }

    public void setLimiteHeuresSupplementaires(double limiteHeuresSupplementaires) {
        this.limiteHeuresSupplementaires = limiteHeuresSupplementaires;
    }

    public double getTauxConversionTD() {
        return tauxConversionTD;
    }

    public void setTauxConversionTD(double tauxConversionTD) {
        this.tauxConversionTD = tauxConversionTD;
    }

    public double getTauxConversionTP() {
        return tauxConversionTP;
    }

    public void setTauxConversionTP(double tauxConversionTP) {
        this.tauxConversionTP = tauxConversionTP;
    }

    public double getTauxConversionCours() {
        return tauxConversionCours;
    }

    public void setTauxConversionCours(double tauxConversionCours) {
        this.tauxConversionCours = tauxConversionCours;
    }
}
