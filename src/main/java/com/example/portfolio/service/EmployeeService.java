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

    public Employee save(Employee employee) {

        if (employee == null) {
            throw new RuntimeException("Employee must not be null");
        }

        if (employee.getEmail() == null || employee.getEmail().isBlank()) {
            throw new RuntimeException("Email must not be empty");
        }

        if (employee.getPhone() == null || employee.getPhone().isBlank()) {
            throw new RuntimeException("Phone must not be empty");
        }

        repository.findByEmail(employee.getEmail())
                .ifPresent(e -> { throw new RuntimeException("Employee already exists with email: " + employee.getEmail()); });

        repository.findByPhone(employee.getPhone())
                .ifPresent(e -> { throw new RuntimeException("Employee already exists with phone: " + employee.getPhone()); });

        if (employee.getAadharNo() != null && repository.existsByAadharNo(employee.getAadharNo())) {
            throw new RuntimeException("Employee already exists with Aadhar: " + employee.getAadharNo());
        }

        if (employee.getPanNO() != null && repository.existsByPanNO(employee.getPanNO())) {
            throw new RuntimeException("Employee already exists with PAN: " + employee.getPanNO());
        }
        if (employee.getPassword() == null || employee.getPassword().isBlank()) {
            throw new RuntimeException("Password must not be empty");
        }


        return repository.save(employee);
    }

    public List<Employee> getAll() {
        List<Employee> list = repository.findAll();
        if (list.isEmpty()) {
            throw new RuntimeException("No employees present in DB");
        }
        return list;
    }

    public Employee getById(Long id) {
        if (id == null) {
            throw new RuntimeException("Employee id must not be null");
        }

        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id " + id));
    }

    public void deleteById(Long id) {
        if (id == null) {
            throw new RuntimeException("Employee id must not be null");
        }

        if (!repository.existsById(id)) {
            throw new RuntimeException("Employee not found with id " + id);
        }

        repository.deleteById(id);
    }

    public Employee getByEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new RuntimeException("Email must not be empty");
        }

        return repository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Employee not found with email " + email));
    }

    public Employee getByPhone(String phone) {
        if (phone == null || phone.isBlank()) {
            throw new RuntimeException("Phone must not be empty");
        }

        return repository.findByPhone(phone)
                .orElseThrow(() -> new RuntimeException("Employee not found with phone " + phone));
    }

    public Employee getByEmployeeId(Long employeeId) {
        if (employeeId == null) {
            throw new RuntimeException("EmployeeId must not be empty");
        }

        return repository.findByEmployeeId(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found with employeeId " + employeeId));
    }

    public Employee getByAadhar(String aadharNo) {
        if (aadharNo == null || aadharNo.isBlank()) {
            throw new RuntimeException("Aadhar must not be empty");
        }

        return repository.findByAadharNo(aadharNo)
                .orElseThrow(() -> new RuntimeException("Employee not found with Aadhar " + aadharNo));
    }

    public List<Employee> getBySkill(String skill) {
        if (skill == null || skill.isBlank()) {
            throw new RuntimeException("Skill must not be empty");
        }

        List<Employee> list = repository.findByPortfolioSkillsContaining(skill);

        if (list.isEmpty()) {
            throw new RuntimeException("No employee found with skill " + skill);
        }

        return list;
    }

    public List<Employee> getByDesignation(String designation) {
        if(designation == null || designation.isBlank()){
            throw new RuntimeException("Designation must no be empty");
        }
        List<Employee> list = repository.findByDesignation(designation);
        if(list.isEmpty()){
            throw new RuntimeException("No emplyee found with designation: " +designation);
        }
        return list;
    }





}
