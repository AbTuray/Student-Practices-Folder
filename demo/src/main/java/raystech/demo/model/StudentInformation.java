package raystech.demo.model;

import jakarta.persistence.*;
import raystech.demo.enums.Gender;

import java.util.Date;

@Entity
public class StudentInformation {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "stu_id")
    private Long id;
    @Column(name = "stu_first_name")
    private String firstName;
    @Column(name = "stu_last_name")
    private String lastName;
    @Column(name = "stu_email")
    private String email;
    @Column(name = "stu_phone_number")
    private String phoneNumber;
    @Column(name = "stu_age")
    private int age;
    @Column(name = "stu_address")
    private String address;
    @Column(name = "stu_created_at")
    private Date createdAt;
    @Enumerated(EnumType.STRING)
    @Column(name = "stu_gender")
    private Gender gender;
    @OneToOne
    private Department department;
    @OneToOne
    private ParentInformation parent;

    // Constructors
    public StudentInformation() {
    }

    public StudentInformation(Long id, String firstName, String lastName, String email, String phoneNumber, int age, String address, Date createdAt, Gender gender, Department department, ParentInformation parent) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.age = age;
        this.address = address;
        this.createdAt = createdAt;
        this.gender = gender;
        this.department = department;
        this.parent = parent;
    }

    // Getters and Setters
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

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public ParentInformation getParent() {
        return parent;
    }

    public void setParent(ParentInformation parent) {
        this.parent = parent;
    }
}
