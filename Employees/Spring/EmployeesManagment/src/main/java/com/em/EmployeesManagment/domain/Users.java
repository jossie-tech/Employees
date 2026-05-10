package com.em.EmployeesManagment.domain;

import java.io.Serializable;
import java.util.List;
import javax.persistence.*;
import javax.validation.constraints.NotEmpty;
import lombok.Data;

/**
 *
 * @author Esteban
 */
@Entity
@Data
@Table(name="users")
public class Users implements Serializable {
    
       private static final long serialVersionUID = 1L;
       
       @Id
       @GeneratedValue(strategy = GenerationType.IDENTITY)
       private Long idUser;
       
       @NotEmpty
       private String username;
       
       @NotEmpty
       private String password;
       
       @OneToMany
       @JoinColumn(name="id_user")
       private List<Rol> roles;
       
}
 