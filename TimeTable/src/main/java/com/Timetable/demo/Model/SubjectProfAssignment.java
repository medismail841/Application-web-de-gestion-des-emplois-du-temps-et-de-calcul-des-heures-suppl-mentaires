package com.Timetable.demo.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class SubjectProfAssignment {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 🔗 Relation vers Subject
    @ManyToOne
    @JsonIgnore

    @JoinColumn(name = "subject_id")
    private Subject subject;

    // 🔗 Relation vers Prof (Teacher)
    @ManyToOne
    @JoinColumn(name = "Teacher_id")
    private Teacher prof;

    // 🎯 Attributs spécifiques à l’affectation
    private int nbrGroupescours;
    private int nbrGroupestd;
    private int nbrGroupestp;
    private int nbrSemaines; // ✅ Nouveau champ ajouté

	public SubjectProfAssignment() {
		}
	public SubjectProfAssignment(Long id, Subject subject, Teacher prof, int nbrGroupescours, int nbrGroupestd,
			int nbrGroupestp, int nbrSemaines) {
		
		this.id = id;
		this.subject = subject;
		this.prof = prof;
		this.nbrGroupescours = nbrGroupescours;
		this.nbrGroupestd = nbrGroupestd;
		this.nbrGroupestp = nbrGroupestp; 
        this.nbrSemaines = nbrSemaines; // ✅ Initialisation

	}
	public Long getId() {
		return id;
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
	public Subject getSubject() {
		return subject;
	} 
	public void setSubject(Subject subject) {
		this.subject = subject;
	}
	public Teacher getProf() {
		return prof;
	}
	public void setProf(Teacher prof) {
		this.prof = prof;
	}
	public int getNbrGroupescours() {
		return nbrGroupescours;
	}
	public void setNbrGroupescours(int nbrGroupescours) {
		this.nbrGroupescours = nbrGroupescours;
	}
	public int getNbrGroupestd() {
		return nbrGroupestd;
	}
	public void setNbrGroupestd(int nbrGroupestd) {
		this.nbrGroupestd = nbrGroupestd;
	}
	public int getNbrGroupestp() {
		return nbrGroupestp;
	}
	public void setNbrGroupestp(int nbrGroupestp) {
		this.nbrGroupestp = nbrGroupestp;
	}

    
    
    
}
