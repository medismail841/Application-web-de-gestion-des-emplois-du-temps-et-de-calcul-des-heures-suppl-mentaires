package com.Timetable.demo.Model;
/*
 🎯 But de la classe Department
Elle représente un département académique dans une faculté ou une université.

Chaque département a un nom (par exemple, "Informatique", "Chimie", etc.).*/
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
public class Department {
	
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	    
	    @Column(name = "Departmentname")
	    private String departmentname;
	    
	    @ManyToOne
	    @JoinColumn(name = "institut_id")
	    private Institut institut;
	    
	    
	    public Department() {
	    }
	    


	    public Department(String departmentname, Institut institut) {
	        this.departmentname = departmentname;
	        this.institut = institut;
	    }



		public Long getId() {
			return id;
		}


		public void setId(Long id) {
			this.id = id;
		}


		public String getDepartmentname() {
			return departmentname;
		}


		public void setDepartmentname(String departmentname) {
			this.departmentname = departmentname;
		}
		
		 public Institut getInstitut() { return institut; }
		    public void setInstitut(Institut institut) { this.institut = institut; }
	    

}
