package com.courseproject.servicecenter.employee;

import com.courseproject.servicecenter.repair.Repair;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.util.List;

@Entity
@Table(name = "employee")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String fullName;
    private String position;
    private String phone;

    @JsonIgnore
    @OneToMany(mappedBy = "employee")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private List<Repair> repairs;

    public Employee () {}

    public Employee(Long id, String fullName, String position, List<Repair> repairs, String phone) {
        this.id = id;
        this.fullName = fullName;
        this.position = position;
        this.repairs = repairs;
        this.phone = phone;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public List<Repair> getRepairs() {
        return repairs;
    }

    public void setRepairs(List<Repair> repairs) {
        this.repairs = repairs;
    }
}
