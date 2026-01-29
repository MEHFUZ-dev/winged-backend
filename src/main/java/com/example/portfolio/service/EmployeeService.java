package com.example.portfolio.service;

import com.example.portfolio.entity.Employee;
import com.example.portfolio.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    // ✅ Save Employee
    public Employee save(Employee employee) {
        return repository.save(employee);
    }

    // ✅ Get All Employees
    public List<Employee> getAll() {
        return repository.findAll();
    }

    // ✅ Get By Id
    public Employee getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id " + id));
    }

    // ✅ Delete By Id
    public void deleteById(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Cannot delete. Employee not found with id " + id);
        }
        repository.deleteById(id);
    }

    // ✅ Delete All Employees
    public void deleteAll() {
        repository.deleteAll();
    }

    // ✅ Search By Designation
    public List<Employee> getByDesignation(String designation) {
        return repository.findByDesignation(designation);
    }

    // ✅ Search By Email
    public Employee getByEmail(String email) {
        return repository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Employee not found with email " + email));
    }

    // ✅ Search By City
    public List<Employee> getByCity(String city) {
        return repository.findByAddressCity(city);
    }

    // ✅ Search By Phone
    public Employee getByPhone(String phone) {
        return repository.findByPhone(phone)
                .orElseThrow(() -> new RuntimeException("Employee not found with phone " + phone));
    }

    // ✅ Search By EmployeeId
    public Employee getByEmployeeId(Long employeeId) {
        return repository.findByEmployeeId(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found with employeeId " + employeeId));
    }

    public Employee getByAadhar(String aadharNo) {
        return repository.findByAadharNo(aadharNo)
                .orElseThrow(() -> new RuntimeException("Employee not found with Aadhar " + aadharNo));
    }

    public List<Employee> getBySkills(String skill) {
        return repository.findByPortfolioSkillsContaining(skill);
    }

    public List<Employee> getBySkill(String skill) {
        return repository.findByPortfolioSkillsContaining(skill);
    }

}
