package com.em.EmployeesManagment.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 *
 * @author Esteban
 */
public class EncryptPassword {

    public static void main(String[] args) {

        var password = "98765";
        System.out.println("password: " + password);
        System.out.println("encrypt passord: " + encryptPassword(password));

    }

    public static String encryptPassword(String password) {

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        return encoder.encode(password);
    }
}
