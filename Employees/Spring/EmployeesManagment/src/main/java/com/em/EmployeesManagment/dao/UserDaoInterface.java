package com.em.EmployeesManagment.dao;

import com.em.EmployeesManagment.domain.Users;
import org.springframework.data.jpa.repository.JpaRepository;
/**
 *
 * @author Esteban
 */
public interface UserDaoInterface extends JpaRepository<Users, Long>{
    
    Users findByUsername(String username);
    
}
