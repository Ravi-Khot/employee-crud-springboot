package com.example.education.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.education.entity.Employee;

@Repository
public interface EmployeeRepository extends MongoRepository<Employee, String> {

}
