package com.example.education.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.example.education.entity.Employee;
import com.example.education.service.EmployeeService;

@RestController
@RequestMapping("/employee") //set the base url path for all endpoint in this controller
@CrossOrigin(origins = "http://localhost:4200")  //Allows requests from your Angular frontend (http://localhost:4200) to access backend (http://localhost:8080).
public class EmployeeController {

    private final EmployeeService employeeService;

    // ✅ Constructor injection (best practice)
    @Autowired
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public Employee createEmployee(@RequestBody Employee employee) {
        return employeeService.createEmployee(employee);
    }

    @GetMapping("/fetch/all")
    public List<Employee> getAllEmployee() {
    	System.out.println("Fetching all details of employee");
        return employeeService.getAllEmployee();
    }

    @GetMapping("/fetch/{id}")
    public Employee getEmployeeById(@PathVariable("id") String id) {
        return employeeService.employeeById(id);
    }
//
//    @PutMapping("/update")
//    @ResponseStatus(HttpStatus.ACCEPTED)
//    public Employee updateEmployee(@RequestBody Employee employee) {
//    	return employeeService.updateEmployee(employee);
//    }

    @PutMapping("/update/{id}")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public Employee updateEmployee(@PathVariable String id, @RequestBody Employee employee) {
        // set the id from URL to ensure correct employee is updated
        employee.setId(id);
        return employeeService.updateEmployee(employee);
    }
    
//    @DeleteMapping("/delete/{id}")
//    @ResponseStatus(HttpStatus.NOT_FOUND)
//    public void deleteEmployeeById(@PathVariable("id") String id) {
//        employeeService.deleteEmployee(id);
//    }
    
    @DeleteMapping("/delete/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteEmployeeById(@PathVariable("id") String id) {
        employeeService.deleteEmployee(id);
    }
}
