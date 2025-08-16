package com.Timetable.demo.Model;

import java.util.List;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table
public class Teacher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @OneToMany(mappedBy = "teacher")
    private Set<Availability> availabilities;

    @Column(name = "FirstName")
    private String firstName;

    @Column(name = "LastName")
    private String lastName;

    @Column(name = "Name_ar")
    private String nameAr;

    @Column(name = "LastName_ar")
    private String lastNameAr;

    @Column(name = "DateOfBirth")
    private String dateOfBirth;

    @Column(name = "DateOfRecruitment")
    private String dateOfRecruitment;

    @Column(name = "Address")
    private String address;

    @Column(name = "Email")
    private String email;

    @Column(name = "PhoneNumber")
    private String phoneNumber;

    @Column(name = "Role")
    private String role;
    
    @Column(name = "DepartmentName", nullable = true)
    private String departmentName;

    @Column(name = "Login")
    private String login;

    @Column(name = "Password")
    private String password;

    @Column(name = "Gender")
    private String gender;
   
    @ManyToOne
    @JoinColumn(name = "grade_id")
    private Grade grade;

    @OneToMany(mappedBy = "prof", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<SubjectProfAssignment> assignments;
    
    private double chargeHoraireTP;
    private double chargeHoraireTD;
    private double chargeHoraireCours;
    private double heuresSupplementaires; // Nouveau champ


    public Teacher() {

    }


    public Teacher(Long id, Set<Availability> availabilities, String firstName, String lastName, String nameAr,
            String lastNameAr, String dateOfBirth, String dateOfRecruitment, String address, String email,
            String phoneNumber, String role, String departmentName, String login, String password,
            String gender, Grade grade, List<SubjectProfAssignment> assignments,
            double chargeHoraireTP, double chargeHoraireTD, double chargeHoraireCours,
            double heuresSupplementaires) {
 this.id = id;
 this.availabilities = availabilities;
 this.firstName = firstName;
 this.lastName = lastName;
 this.nameAr = nameAr;
 this.lastNameAr = lastNameAr;
 this.dateOfBirth = dateOfBirth;
 this.dateOfRecruitment = dateOfRecruitment;
 this.address = address;
 this.email = email;
 this.phoneNumber = phoneNumber;
 this.role = role;
 this.departmentName = departmentName;
 this.login = login;
 this.password = password;
 this.gender = gender;
 this.grade = grade;
 this.assignments = assignments;
 this.chargeHoraireTP = chargeHoraireTP;
 this.chargeHoraireTD = chargeHoraireTD;
 this.chargeHoraireCours = chargeHoraireCours;
 this.heuresSupplementaires = heuresSupplementaires;
}

	public List<SubjectProfAssignment> getAssignments() {
        return assignments;
    }

    public void setAssignments(List<SubjectProfAssignment> assignments) {
        this.assignments = assignments;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
    

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getNameAr() {
        return nameAr;
    }

    public void setNameAr(String nameAr) {
        this.nameAr = nameAr;
    }

    public String getLastNameAr() {
        return lastNameAr;
    }

    public void setLastNameAr(String lastNameAr) {
        this.lastNameAr = lastNameAr;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getDateOfRecruitment() {
        return dateOfRecruitment;
    }

    public void setDateOfRecruitment(String dateOfRecruitment) {
        this.dateOfRecruitment = dateOfRecruitment;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
    public Grade getGrade() {
        return grade;
    }

    public void setGrade(Grade grade) {
        this.grade = grade;
    }
    // Getters et setters
    public double getChargeHoraireTP() { return chargeHoraireTP; }
    public void setChargeHoraireTP(double chargeHoraireTP) { this.chargeHoraireTP = chargeHoraireTP; }

    public double getChargeHoraireTD() { return chargeHoraireTD; }
    public void setChargeHoraireTD(double chargeHoraireTD) { this.chargeHoraireTD = chargeHoraireTD; }

    public double getChargeHoraireCours() { return chargeHoraireCours; }
    public void setChargeHoraireCours(double chargeHoraireCours) { this.chargeHoraireCours = chargeHoraireCours; }

    public double getHeuresSupplementaires() { return heuresSupplementaires; }
    public void setHeuresSupplementaires(double heuresSupplementaires) { this.heuresSupplementaires = heuresSupplementaires; }

}
