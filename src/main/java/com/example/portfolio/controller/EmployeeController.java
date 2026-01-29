package com.example.portfolio.controller;

import com.example.portfolio.entity.Employee;
import com.example.portfolio.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "*")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping("/create-user")
    public ResponseEntity<Employee> save(@Valid @RequestBody Employee employee) {
        return new ResponseEntity<>(service.save(employee), HttpStatus.CREATED);
    }

    @GetMapping("/all-users")
    public ResponseEntity<List<Employee>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/user-by-id/{id}")
    public ResponseEntity<Employee> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @DeleteMapping("/delete-by-id/{id}")
    public ResponseEntity<String> deleteById(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.ok("Employee deleted with id " + id);
    }

    @GetMapping("/user-by-email/{email}")
    public ResponseEntity<Employee> getByEmail(@PathVariable String email) {
        return ResponseEntity.ok(service.getByEmail(email));
    }

    @GetMapping("/user-by-empId/{employeeId}")
    public ResponseEntity<Employee> getByEmployeeId(@PathVariable Long employeeId) {
        return ResponseEntity.ok(service.getByEmployeeId(employeeId));
    }

    @GetMapping("/user-by-designation/{designation}")
    public ResponseEntity<List<Employee>> getByDesignation(@PathVariable String designation) {
        return ResponseEntity.ok(service.getByDesignation(designation));
    }

    @GetMapping("/user-by-phone/{phone}")
    public ResponseEntity<Employee> getByPhone(@PathVariable String phone) {
        return ResponseEntity.ok(service.getByPhone(phone));
    }

    @GetMapping("/user-by-skill/{skill}")
    public ResponseEntity<List<Employee>> getBySkill(@PathVariable String skill) {
        return ResponseEntity.ok(service.getBySkill(skill));
    }


    @GetMapping("/user-by-aadhar/{aadharNo}")
    public ResponseEntity<Employee> getByAadhar(@PathVariable String aadharNo) {
        return ResponseEntity.ok(service.getByAadhar(aadharNo));
    }


}
