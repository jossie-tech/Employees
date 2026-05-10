package com.em.EmployeesManagment.dao;

import com.em.EmployeesManagment.domain.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Data layer
 * @author Esteban
 */
public interface EmployeeDaoInterface extends JpaRepository<Employee, Long>{
    
    
}
