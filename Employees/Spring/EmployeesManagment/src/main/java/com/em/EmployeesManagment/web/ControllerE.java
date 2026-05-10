package com.em.EmployeesManagment.web;

import com.em.EmployeesManagment.domain.Employee;
import com.em.EmployeesManagment.service.EmployeeServiceInterface;
import javax.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RestController;

/**
 * Presentation Layer with thymeleaf MVC
 * @author Esteban
 */
@Controller
@Slf4j
public class ControllerE {

    @Autowired
    private EmployeeServiceInterface employeeService;

    @GetMapping("/")
    public String beggining(Model model, @AuthenticationPrincipal User user) {//add information to share in the view
        var message = "Welcome to employee management";
        var employees = employeeService.employeeList();
        log.info("Running Controller");
        log.info("the user who logged in" + user);
        model.addAttribute("message", message);
        model.addAttribute("employees", employees);
        return "index";
    }
    
    @GetMapping("/add")
    public String add(Employee employee){
        return "modify";
    }
    
    @PostMapping("/save")
    public String save(@Valid Employee employee, Errors errors){
        if(errors.hasErrors()){
            return "modify";
        }
        employeeService.save(employee);
        return "redirect:/";
    }
    
    @GetMapping("/edit/{id_employee}")
    public String edit(Employee employee, Model model){
        employee = employeeService.findEmployee(employee);
        model.addAttribute("employee", employee);
        return "modify";
    }
    
    @GetMapping("/delete")
    public String delete(Employee employee){
        employeeService.delete(employee);
        return "redirect:/";
    }
}
