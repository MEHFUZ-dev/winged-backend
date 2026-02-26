package com.example.portfolio.service;

import com.example.portfolio.entity.BlacklistedToken;
import com.example.portfolio.entity.Employee;
import com.example.portfolio.repository.BlacklistedTokenRepository;
import com.example.portfolio.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {

    @Autowired
    private EmployeeRepository repository;

    @Autowired
    private BlacklistedTokenRepository blacklistedTokenRepository;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    // ===================== LOGIN =====================
    public Map<String, Object> login(String email, String password) {

        if (email == null || email.isBlank())
            throw new RuntimeException("Email must not be empty");

        if (password == null || password.isBlank())
            throw new RuntimeException("Password must not be empty");

        Employee emp = repository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Invalid email"));

        // 🔐 SECURE PASSWORD CHECK
        if (!passwordEncoder.matches(password, emp.getPassword()))
            throw new RuntimeException("Invalid password");

        // Generate JWT
        String token = jwtService.generateToken(emp.getEmail());

        Map<String, Object> res = new HashMap<>();
        res.put("message", "Login successful");
        res.put("token", token);
        res.put("employeeId", emp.getEmployeeId());
        res.put("email", emp.getEmail());

        return res;
    }

    // ===================== REGISTER (ADD THIS IF NOT PRESENT) =====================
    public Employee register(Employee employee) {

        if (employee == null)
            throw new RuntimeException("Employee must not be null");

        if (employee.getEmail() == null || employee.getEmail().isBlank())
            throw new RuntimeException("Email must not be empty");

        if (employee.getPassword() == null || employee.getPassword().isBlank())
            throw new RuntimeException("Password must not be empty");

        repository.findByEmail(employee.getEmail())
                .ifPresent(e -> {
                    throw new RuntimeException("Email already registered: " + employee.getEmail());
                });

        // 🔐 ENCODE PASSWORD BEFORE SAVING
        employee.setPassword(passwordEncoder.encode(employee.getPassword()));

        return repository.save(employee);
    }

    // ===================== LOGOUT =====================
    public void logout(String token) {

        if (token == null || token.isBlank())
            throw new RuntimeException("Token must not be empty");

        if (blacklistedTokenRepository.existsByToken(token))
            throw new RuntimeException("Token already blacklisted");

        if (jwtService.isTokenExpired(token))
            throw new RuntimeException("Token already expired");

        BlacklistedToken blacklistedToken = new BlacklistedToken();
        blacklistedToken.setToken(token);
        blacklistedToken.setExpiryDate(jwtService.extractExpiration(token));

        blacklistedTokenRepository.save(blacklistedToken);
    }
}
