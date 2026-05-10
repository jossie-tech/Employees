package com.em.EmployeesManagment.domain;

import java.io.Serializable;
import javax.persistence.*;
import javax.validation.constraints.Email;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import lombok.Data;

/**
 *
 * @author Esteban
 */
@Data//constructor getter and setter
@Entity
@Table(name = "employee")
public class Employee implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_employee;

    @NotEmpty(message="The name don`t must empty")
    private String name;
    @NotEmpty(message="The last name don`t must empty")
    private String last_name;
    @NotEmpty(message="The email don`t must empty")
    @Email(message="The email must be format email")
    private String email;
    @NotNull(message="The phone number don`t must empty")
    private String phone_number;
    @NotEmpty(message="The direction don`t must empty")
    private String direction;
    @NotEmpty(message="The charge don`t must empty")
    private String charge;
    @NotEmpty(message="The project don`t must empty")
    private String project;

}
