package com.courseproject.servicecenter.employee;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees () {
        return new ResponseEntity<>(employeeService.getAllEmployees(), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<String> createEmployee (@RequestBody Employee employee) {
        this.employeeService.createEmployee(employee);

        return new ResponseEntity<>("Employee successfully created!", HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById (@PathVariable Long id) {
        Employee employee = employeeService.getEmployeeById(id);

        if (employee == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(employee, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateEmployee (@PathVariable Long id, @RequestBody Employee updatedEmployee) {
        boolean updated = employeeService.updateEmployee(id, updatedEmployee);
        if (updated) {
            return  ResponseEntity.ok("Employee was updated");
        }
        return new ResponseEntity<>("Employee was not updated", HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee (@PathVariable Long id) {
        boolean isDeleted = employeeService.deleteEmployee(id);
        if (isDeleted) {
            return ResponseEntity.ok("Employee was deleted");
        }
        return new ResponseEntity<>("Employee was not deleted", HttpStatus.NOT_FOUND);
    }
}
