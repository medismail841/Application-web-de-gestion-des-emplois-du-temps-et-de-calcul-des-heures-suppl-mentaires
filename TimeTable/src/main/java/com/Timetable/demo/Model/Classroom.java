package com.Timetable.demo.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table
public class Classroom {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "classroomname")
    private String classname;

    @Column(name = "capacity")
    private int capacity;

    @Column(name = "type")
    private String type;

    @ManyToOne
    @JoinColumn(name = "block_id")
    private Block block;

    @ManyToMany(mappedBy = "classrooms")
    @JsonIgnore
    private List<Subject> subjects;

    public Classroom() {}

    public Classroom(String classname, int capacity, String type, Block block) {
        this.classname = classname;
        this.capacity = capacity;
        this.type = type;
        this.block = block;
    }

    // Getters and setters for the "Type" property
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    // Getters and setters for the existing properties
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getClassname() {
        return classname;
    }

    public void setClassname(String classname) {
        this.classname = classname;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public Block getBlock() {
        return block;
    }

    public void setBlock(Block block) {
        this.block = block;
    }

    public List<Subject> getSubjects() {
        return subjects;
    }

    public void setSubjects(List<Subject> subjects) {
        this.subjects = subjects;
    }
}
