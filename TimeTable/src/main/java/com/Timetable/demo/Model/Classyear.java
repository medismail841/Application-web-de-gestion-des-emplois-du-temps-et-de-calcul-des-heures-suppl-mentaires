package com.Timetable.demo.Model;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table
public class Classyear {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "Classyearname")
    private String classyearname;
    
    
    @ManyToOne
    @JoinColumn(name = "diploma_id") // Assuming this is the foreign key column in the Diploma table
    private Diploma diploma;
    
   

    @OneToOne(mappedBy = "classyear", cascade = CascadeType.ALL)
 //  @JsonBackReference
   // @JsonIgnore
  //  @JsonManagedReference
    private Annex1 annex1;
    
// // Dans Classyear
//    @OneToMany(mappedBy = "classyear", cascade = CascadeType.ALL, orphanRemoval = true)
//    private List<SubjectSchedule> subjectSchedules = new ArrayList<>();
//    
//    
 
    public Classyear() {
    }
    


	public Classyear(String classyearname ,Diploma diploma) {
		super();
		this.classyearname = classyearname;
		this.diploma=diploma;
	}



	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public String getClassyearname() {
		return classyearname;
	}


	public void setClassyearname(String classyearname) {
		this.classyearname = classyearname;
	}
	public Diploma getDiploma() {
        return diploma;
    }

    public void setDiploma(Diploma diploma) {
        this.diploma = diploma;
    }
   
//    public List<SubjectSchedule> getSubjectSchedules() {
//        return subjectSchedules;
//    }
//
//    public void setSubjectSchedules(List<SubjectSchedule> subjectSchedules) {
//        this.subjectSchedules = subjectSchedules;
//    }

    public Annex1 getAnnex1() {
        return annex1;
    }

    public void setAnnex1(Annex1 annex1) {
        this.annex1 = annex1;
    }


}
