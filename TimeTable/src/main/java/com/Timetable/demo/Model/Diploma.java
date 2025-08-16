package com.Timetable.demo.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table
public class Diploma {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "Diplomaname")
    private String diplomaname;
    
    @Column(name = "DiplomaType")
    private String diplomaType;
    
    @ManyToOne
    @JoinColumn(name = "department_id") // Assuming this is the foreign key column in the Diploma table
    private Department department; // Reference to the department this diploma belongs to
    
    public Diploma() {
    }
    
    public Diploma(String diplomaname ,String diplomaType, Department department) {
    	this.diplomaname = diplomaname;
        this.diplomaType = diplomaType;
        this.department = department;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
    public String getDiplomaname() {
        return diplomaname;
    }

    public void setDiplomaname(String diplomaname) {
        this.diplomaname = diplomaname;
    }

    public String getDiplomaType() {
        return diplomaType;
    }

    public void setDiplomaType(String diplomaType) {
        this.diplomaType = diplomaType;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}
