package raystech.demo.model;

import jakarta.persistence.*;

@Entity
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "dpt_id")
    private Long id;
    @Column(name = "dpt_name")
    private String name;
    @Column(name = "dpt_status")
    private boolean status;

    // Constructors
    public Department() {
    }

    public Department(Long id, String name, boolean status) {
        this.id = id;
        this.name = name;
        this.status = status;
    }

    // Getters and Setter
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public boolean getStatus() {
        return status;
    }
}
