package com.example.portfolio.service;

import com.example.portfolio.entity.Employee;
import com.example.portfolio.entity.Portfolio;
import com.example.portfolio.repository.EmployeeRepository;
import com.example.portfolio.repository.PortfolioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PortfolioService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private PortfolioRepository portfolioRepository;

    public Portfolio addPortfolio(Long employeeId, Portfolio portfolio) {
        try {

            if (employeeId == null) {
                throw new RuntimeException("EmployeeId must not be null");
            }

            Employee employee = employeeRepository.findByEmployeeId(employeeId)
                    .orElseThrow(() -> new RuntimeException("Employee not found with employeeId " + employeeId));

            if (employee.getPortfolio() != null) {
                throw new RuntimeException("Portfolio already exists for employeeId " + employeeId);
            }

            if (portfolio == null) {
                throw new RuntimeException("Portfolio must not be null");
            }

            Portfolio saved = portfolioRepository.save(portfolio);

            employee.setPortfolio(saved);
            employeeRepository.save(employee);

            return saved;

        } catch (RuntimeException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public Portfolio getPortfolio(Long employeeId) {
        try {

            if (employeeId == null) {
                throw new RuntimeException("EmployeeId must not be null");
            }

            Employee employee = employeeRepository.findByEmployeeId(employeeId)
                    .orElseThrow(() -> new RuntimeException("Employee not found with employeeId " + employeeId));

            if (employee.getPortfolio() == null) {
                throw new RuntimeException("Portfolio not found for employeeId " + employeeId);
            }

            return employee.getPortfolio();

        } catch (RuntimeException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public String deletePortfolio(Long employeeId) {
        try {

            if (employeeId == null) {
                throw new RuntimeException("EmployeeId must not be null");
            }

            Employee employee = employeeRepository.findByEmployeeId(employeeId)
                    .orElseThrow(() -> new RuntimeException("Employee not found with employeeId " + employeeId));

            Portfolio portfolio = employee.getPortfolio();

            if (portfolio == null) {
                throw new RuntimeException("No portfolio found for employeeId " + employeeId);
            }

            employee.setPortfolio(null);
            employeeRepository.save(employee);

            portfolioRepository.delete(portfolio);

            return "Portfolio deleted successfully for employeeId " + employeeId;

        } catch (RuntimeException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public Portfolio updatePortfolio(Long id, Portfolio req) {
        try {

            if (id == null) {
                throw new RuntimeException("Portfolio id must not be null");
            }

            Portfolio db = portfolioRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Portfolio not found with id " + id));

            if (req.getDesignation() != null && !req.getDesignation().isBlank()) {
                db.setDesignation(req.getDesignation());
            }

            if (req.getSkills() != null && !req.getSkills().isEmpty()) {
                db.setSkills(req.getSkills());
            }

            return portfolioRepository.save(db);

        } catch (RuntimeException e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
