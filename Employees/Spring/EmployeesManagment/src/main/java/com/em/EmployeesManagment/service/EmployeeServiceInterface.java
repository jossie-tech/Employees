package com.em.EmployeesManagment.service;

import com.em.EmployeesManagment.domain.Employee;
import java.util.List;

/**
 * Business Layer CRUD
 * @author Esteban
 */
public interface EmployeeServiceInterface {
    
    public List<Employee> employeeList();
    
    public void save(Employee employee);
    
    public void delete(Employee emplotyee);
    
    public Employee findEmployee(Employee employee);
}
