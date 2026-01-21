package com.example.portfolio.controller;

import com.example.portfolio.entity.Portfolio;
import com.example.portfolio.repository.PortfolioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/portfolio")
public class PortfolioController {

    @Autowired
    private PortfolioRepository portfolioRepository;

    // ---------------- CREATE ----------------
    @PostMapping
    public Portfolio savePortfolio(@RequestBody Portfolio portfolio) {
        return portfolioRepository.save(portfolio);
    }

    // ---------------- READ ALL ----------------
    @GetMapping
    public ResponseEntity<List<Portfolio>> getAllPortfolios() {
        List<Portfolio> list = portfolioRepository.findAll();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    // ---------------- READ BY ID ----------------
    @GetMapping("/{id}")
    public ResponseEntity<Portfolio> getPortfolioById(@PathVariable Long id) {
        Portfolio portfolio = portfolioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Portfolio with ID " + id + " not found"));
        return new ResponseEntity<>(portfolio, HttpStatus.OK);
    }

    // ---------------- DELETE ----------------
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteByID(@PathVariable Long id) {
        Portfolio portfolio = portfolioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Portfolio with ID " + id + " not found"));

        portfolioRepository.delete(portfolio);
        return new ResponseEntity<>("Deleted portfolio of " + portfolio.getFullName(), HttpStatus.OK);
    }

    // ---------------- PARTIAL UPDATE (your existing one) ----------------
    @PatchMapping("/{id}")
    public ResponseEntity<Portfolio> updatePortfolioFields(
            @PathVariable Long id,
            @RequestBody Map<String, Object> updates) {

        Portfolio portfolio = portfolioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Portfolio with ID " + id + " not found"));

        updates.forEach((key, value) -> {
            switch (key) {
                case "fullName":
                    portfolio.setFullName((String) value);
                    break;
                case "department":
                    portfolio.setDepartment((String) value);
                    break;
                case "email":
                    portfolio.setEmail((String) value);
                    break;
                case "phone":
                    portfolio.setPhone((String) value);
                    break;
                case "skills":
                    portfolio.setSkills((String) value);
                    break;
                case "startDate":
                    portfolio.setStartDate((String) value);
                    break;
                case "endDate":
                    portfolio.setEndDate((String) value);
                    break;
                // keep it exactly as your original update logic
            }
        });

        Portfolio updatedPortfolio = portfolioRepository.save(portfolio);
        return new ResponseEntity<>(updatedPortfolio, HttpStatus.OK);
    }
}
