package com.Timetable.demo.Model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.*;

@Entity
@Table(name = "horaire_enseignement")
public class SubjectSchedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int nbrSemaines;

    private int semestre;

    private int dureeTP;

    private int dureeTD;

    private int dureeCours;
    
    private int volumeHoraireCours;
    private int volumeHoraireTd;
    private int volumeHoraireTp;

    @ManyToOne
    @JoinColumn(name = "subject_id", nullable = false)
  //  @JsonBackReference("subject-schedule")
    
    private Subject subject;

//    @ManyToOne
//    @JoinColumn(name = "classyear_id", nullable = false)
//    @JsonIgnoreProperties("subjectSchedules")
//    
//    private Classyear classyear;

    // Constructeur vide  subjectSchedules
    public SubjectSchedule() {}

    // Constructeur avec paramètres
//    public SubjectSchedule(int nbrSemaines, int semestre, int dureeTP, int dureeTD, int dureeCours, Subject subject, Classyear classyear) {
//        this.nbrSemaines = nbrSemaines;
//        this.semestre = semestre;
//        this.dureeTP = dureeTP;
//        this.dureeTD = dureeTD;
//        this.dureeCours = dureeCours;
//        this.subject = subject;
//        this.classyear = classyear;
//    }
    public SubjectSchedule(
    	    int nbrSemaines,
    	    int semestre,
    	    int dureeTP,
    	    int dureeTD,
    	    int dureeCours,
    	    int volumeHoraireCours,
    	    int volumeHoraireTd,
    	    int volumeHoraireTp,
    	    Subject subject/*,
    	    /*Classyear classyear*/
    	) {
    	    this.nbrSemaines = nbrSemaines;
    	    this.semestre = semestre;
    	    this.dureeTP = dureeTP;
    	    this.dureeTD = dureeTD;
    	    this.dureeCours = dureeCours;
    	    this.volumeHoraireCours = volumeHoraireCours;
    	    this.volumeHoraireTd = volumeHoraireTd;
    	    this.volumeHoraireTp = volumeHoraireTp;
    	    this.subject = subject;/*;
    	    this.classyear = classyear;*/
    	}

    // Getters et Setters

    public Long getId() {
        return id;
    }
    public int getVolumeHoraireCours() {
		return volumeHoraireCours;
	}

	public void setVolumeHoraireCours(int volumeHoraireCours) {
		this.volumeHoraireCours = volumeHoraireCours;
	}

	public int getVolumeHoraireTd() {
		return volumeHoraireTd;
	}

	public void setVolumeHoraireTd(int volumeHoraireTd) {
		this.volumeHoraireTd = volumeHoraireTd;
	}

	public int getVolumeHoraireTp() {
		return volumeHoraireTp;
	}

	public void setVolumeHoraireTp(int volumeHoraireTp) {
		this.volumeHoraireTp = volumeHoraireTp;
	}
    public void setId(Long id) {
        this.id = id;
    }

    public int getNbrSemaines() {
        return nbrSemaines;
    }

    public void setNbrSemaines(int nbrSemaines) {
        this.nbrSemaines = nbrSemaines;
    }

    public int getSemestre() {
        return semestre;
    }

    public void setSemestre(int semestre) {
        this.semestre = semestre;
    }

    public int getDureeTP() {
        return dureeTP;
    }

    public void setDureeTP(int dureeTP) {
        this.dureeTP = dureeTP;
    }

    public int getDureeTD() {
        return dureeTD;
    }

    public void setDureeTD(int dureeTD) {
        this.dureeTD = dureeTD;
    }

    public int getDureeCours() {
        return dureeCours;
    }

    public void setDureeCours(int dureeCours) {
        this.dureeCours = dureeCours;
    }

    public Subject getSubject() {
        return subject;
    }

    public void setSubject(Subject subject) {
        this.subject = subject;
    }

//    public Classyear getClassyear() {
//        return classyear;
//    }
//
//    public void setClassyear(Classyear classyear) {
//        this.classyear = classyear;
//    }

    @Override
    public String toString() {
        return "SubjectSchedule{" +
                "id=" + id +
                ", nbrSemaines=" + nbrSemaines +
                ", semestre=" + semestre +
                ", dureeTP=" + dureeTP +
                ", dureeTD=" + dureeTD +
                ", dureeCours=" + dureeCours +
                ", subject=" + (subject != null ? subject.getId() : null) +
               // ", classyear=" + (classyear != null ? classyear.getId() : null) +
                '}';
    }
}
