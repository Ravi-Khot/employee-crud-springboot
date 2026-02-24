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
//
//package com.example.education.service;
//
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//import java.util.UUID;
//
//import org.springframework.stereotype.Service;
//
//import com.example.education.entity.Employee;
//
//@Service
//public class EmployeeService {
//
//    // Fake in-memory database
//    private final Map<String, Employee> fakeDb = new HashMap<>();
//
//    // CREATE
//    public Employee createEmployee(Employee employee) {
//        if (employee.getId() == null || employee.getId().isEmpty()) {
//            employee.setId(UUID.randomUUID().toString()); // auto-generate ID
//        }
//        fakeDb.put(employee.getId(), employee);
//        return employee;
//    }
//
//    // READ all
//    public List<Employee> getAllEmployee() {
//        return new ArrayList<>(fakeDb.values());
//    }
//
//    // READ by ID
//    public Employee employeeById(String id) {
//        return fakeDb.get(id);
//    }
//
//    // UPDATE
//    public Employee updateEmployee(Employee employee) {
//        if (employee.getId() == null || !fakeDb.containsKey(employee.getId())) {
//            throw new RuntimeException("Employee not found for update!");
//        }
//        fakeDb.put(employee.getId(), employee);
//        return employee;
//    }
//
//    // DELETE
//    public void deleteEmployee(String id) {
//        fakeDb.remove(id);
//    }
//}

