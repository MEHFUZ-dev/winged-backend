package com.example.portfolio.service;

import com.example.portfolio.entity.Employee;
import com.example.portfolio.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class AuthService {

    @Autowired
    private EmployeeRepository repository;

    public Map<String, Object> login(String email, String password) {

        if (email == null || password == null)
            throw new RuntimeException("Email and password required");

        Employee emp = repository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Invalid email"));

        if (!emp.getPassword().equals(password))
            throw new RuntimeException("Invalid password");

        String token = UUID.randomUUID().toString();
        emp.setToken(token);
        repository.save(emp);

        Map<String, Object> res = new HashMap<>();
        res.put("message", "Login successful");
        res.put("token", token);
        res.put("employeeId", emp.getEmployeeId());

        return res;
    }

    public String logout(String token) {

        if (token == null || token.isBlank())
            throw new RuntimeException("Token required");

        Employee emp = repository.findByToken(token)
                .orElseThrow(() -> new RuntimeException("Invalid token"));

        emp.setToken(null);
        repository.save(emp);

        return "Logout successful";
    }
}
