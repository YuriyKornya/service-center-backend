package com.courseproject.servicecenter.employee;

import java.util.List;

public interface IEmployeeService {
    List<Employee> getAllEmployees ();
    Employee getEmployeeById (Long id);
    Employee createEmployee (Employee employee);
    boolean updateEmployee (Long id, Employee employee);
    boolean deleteEmployee (Long id);
}
