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
    public ResponseEntity<?> save(@Valid @RequestBody Employee employee) {
        try {
            return new ResponseEntity<>(service.save(employee), HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/all-users")
    public ResponseEntity<?> getAll() {
        try {
            return ResponseEntity.ok(service.getAll());
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/user-by-id/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(service.getById(id));
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/delete-by-id/{id}")
    public ResponseEntity<?> deleteById(@PathVariable Long id) {
        try {
            service.deleteById(id);
            return ResponseEntity.ok("Employee deleted with id " + id);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/user-by-email/{email}")
    public ResponseEntity<?> getByEmail(@PathVariable String email) {
        try {
            return ResponseEntity.ok(service.getByEmail(email));
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/user-by-phone/{phone}")
    public ResponseEntity<?> getByPhone(@PathVariable String phone) {
        try {
            return ResponseEntity.ok(service.getByPhone(phone));
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/user-by-empId/{employeeId}")
    public ResponseEntity<?> getByEmployeeId(@PathVariable Long employeeId) {
        try {
            return ResponseEntity.ok(service.getByEmployeeId(employeeId));
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/user-by-designation/{designation}")
    public ResponseEntity<?> getByDesignation(@PathVariable String designation) {
        try {
            return ResponseEntity.ok(service.getByDesignation(designation));
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

//    @GetMapping("/user-by-phone/{phone}")
//    public ResponseEntity<?> getByPhone2(@PathVariable String phone) {
//        try {
//            return ResponseEntity.ok(service.getByPhone(phone));
//        } catch (Exception e) {
//            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
//        }
//    }

    @GetMapping("/user-by-skill/{skill}")
    public ResponseEntity<?> getBySkill(@PathVariable String skill) {
        try {

            return ResponseEntity.ok(service.getBySkill(skill));

        } catch (Exception e) {

            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/user-by-aadhar/{aadharNo}")
    public ResponseEntity<?> getByAadhar(@PathVariable String aadharNo) {
        try {
            return ResponseEntity.ok(service.getByAadhar(aadharNo));
        } catch (Exception e) {

            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }



}
