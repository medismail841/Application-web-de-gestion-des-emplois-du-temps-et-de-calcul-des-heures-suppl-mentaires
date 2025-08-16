package com.Timetable.demo.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;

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
public class Classgroup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "Groupname")
    private String groupname;

    @ManyToOne
   
    @JoinColumn(name = "classyear_id") // Assuming this is the foreign key column in the Classyear table
    private Classyear classyear;

    public Classgroup() {
    }

    public Classgroup(String groupname, Classyear classyear) {
        super();
        this.groupname = groupname;
        this.classyear = classyear;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getGroupname() {
        return groupname;
    }

    public void setGroupname(String groupname) {
        this.groupname = groupname;
    }

    public Classyear getClassyear() {
        return classyear;
    }

    public void setClassyear(Classyear classyear) {
        this.classyear = classyear;
    }
}
