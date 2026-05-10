package com.em.EmployeesManagment.service;

import com.em.EmployeesManagment.dao.EmployeeDaoInterface;
import com.em.EmployeesManagment.domain.Employee;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implementation CRUD
 * @author Esteban
 */
@Service
public class EmployeeServiceImpl implements EmployeeServiceInterface{

    @Autowired
    private EmployeeDaoInterface employeeDao;
    
    @Override
    @Transactional(readOnly = true)//read
    public List<Employee> employeeList() {
        return (List<Employee>) employeeDao.findAll();
    }

    @Override
    @Transactional
    public void save(Employee employee) {
        employeeDao.save(employee);
    }

    @Override
    @Transactional
    public void delete(Employee employee) {
        employeeDao.delete(employee);
    }

    @Override
    @Transactional(readOnly = true)
    public Employee findEmployee(Employee employee) {
        return employeeDao.findById(employee.getId_employee()).orElse(null);
    }
    
}
