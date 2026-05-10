package com.em.EmployeesManagment.service;

import com.em.EmployeesManagment.dao.UserDaoInterface;
import com.em.EmployeesManagment.domain.Rol;
import com.em.EmployeesManagment.domain.Users;
import java.util.ArrayList;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author Esteban
 */
@Service("userDetailsService")
@Slf4j
public class UserService implements UserDetailsService{

    @Autowired
    private UserDaoInterface userDao;
    
    @Override
    @Transactional(readOnly=true)
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users user = userDao.findByUsername(username);
        
        if(user == null){
            throw new UsernameNotFoundException(username);
        }
        
        var rols = new ArrayList<GrantedAuthority>();
        
        for(Rol rol : user.getRoles()){
            rols.add(new SimpleGrantedAuthority(rol.getName()));
        }
        return new User(user.getUsername(), user.getPassword(), rols);
    }
    
    
}
