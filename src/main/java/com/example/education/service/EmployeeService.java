package com.example.education.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.education.entity.Employee;
import com.example.education.exception.EmployeeNotFountException;
import com.example.education.repository.EmployeeRepository;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    // ✅ Only constructor injection
    @Autowired
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public Employee createEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    public List<Employee> getAllEmployee() {
        return employeeRepository.findAll();
    }

    public Employee employeeById(String id) {
        return employeeRepository.findById(id)
        		.orElseThrow(()->new EmployeeNotFountException("Id not found"));
    }

    public Employee updateEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

//    public void deleteEmployee(String id) {
//        employeeRepository.deleteById(id);
//    }
    
    public void deleteEmployee(String id) {
        if (!employeeRepository.existsById(id)) {
            throw new EmployeeNotFountException("Employee not found with id: " + id);
        }
        employeeRepository.deleteById(id);
    }
}


