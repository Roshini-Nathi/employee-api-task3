package com.example.employee_api.controller;

import com.example.employee_api.entity.Employee;
import com.example.employee_api.repository.EmployeeRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeRepository repo;

    public EmployeeController(EmployeeRepository repo) {
        this.repo = repo;
    }

    // CREATE
    @PostMapping
    public Employee add(@RequestBody Employee emp) {
        return repo.save(emp);
    }

    // READ ALL
    @GetMapping
    public List<Employee> getAll() {
        return repo.findAll();
    }

    // UPDATE
    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable Long id, @RequestBody Employee emp) {
        emp.setId(id);
        return repo.save(emp);
    }
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        repo.deleteById(id);
        return "Employee deleted successfully";
    }
}