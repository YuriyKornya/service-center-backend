package com.courseproject.servicecenter.repair;

import com.courseproject.servicecenter.device.Device;
import com.courseproject.servicecenter.employee.Employee;
import jakarta.persistence.*;


@Entity
@Table(name = "repair")
public class Repair {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String problemDescription;
    private String status;
    private Double cost;

    @ManyToOne
    @JoinColumn(name = "device_id")
    private Device device;

    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;


    public Repair() {}

    public Repair(Long id, String problemDescription, String status, Double cost, Device device, Employee employee) {
        this.id = id;
        this.problemDescription = problemDescription;
        this.status = status;
        this.cost = cost;
        this.device = device;
        this.employee = employee;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProblemDescription() {
        return problemDescription;
    }

    public void setProblemDescription(String problemDescription) {
        this.problemDescription = problemDescription;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Double getCost() {
        return cost;
    }

    public void setCost(Double cost) {
        this.cost = cost;
    }

    public Device getDevice() {
        return device;
    }

    public void setDevice(Device device) {
        this.device = device;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }
}
