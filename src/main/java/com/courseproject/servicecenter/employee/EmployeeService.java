package com.courseproject.servicecenter.employee;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService implements IEmployeeService{
    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public List<Employee> getAllEmployees () {
        return employeeRepository.findAll();
    }

    @Override
    public Employee getEmployeeById (Long id) {
        return employeeRepository.findById(id).orElse(null);
    }

    @Override
    public Employee createEmployee (Employee employee) {
       return employeeRepository.save(employee);
    }

    @Override
    public boolean updateEmployee (Long id, Employee updatedEmployee) {
        Optional<Employee> employeeOptional = employeeRepository.findById(id);
        if (employeeOptional.isPresent()) {
            Employee employee = employeeOptional.get();
            employee.setFullName(updatedEmployee.getFullName());
            employee.setPosition(updatedEmployee.getPosition());
            employee.setPhone(updatedEmployee.getPhone());
            employeeRepository.save(employee);
            return true;
        }
        return false;
    }

    @Override
    public  boolean deleteEmployee (Long id) {
        if (!employeeRepository.existsById(id)) {
            return false;
        }
        employeeRepository.deleteById(id);
        return true;
    }
}
