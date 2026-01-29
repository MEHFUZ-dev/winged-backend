package com.example.portfolio.controller;

import com.example.portfolio.entity.Portfolio;
import com.example.portfolio.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/portfolios")
public class PortfolioController {

    @Autowired
    private EmployeeService portfolioService;

    @PostMapping("/save")
    public ResponseEntity<Portfolio> savePortfolio(@RequestBody Portfolio portfolio) {
        Portfolio savedPortfolio = portfolioService.savePortfolio(portfolio);
        return ResponseEntity.ok(savedPortfolio);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Portfolio>> getAllPortfolios() {
        List<Portfolio> portfolios = portfolioService.getAllPortfolios();
        return ResponseEntity.ok(portfolios);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Portfolio> getPortfolioById(@PathVariable Long id) {
        Portfolio portfolio = portfolioService.getPortfolioById(id);
        if (portfolio == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(portfolio);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deletePortfolio(@PathVariable Long id) {
        portfolioService.deletePortfolio(id);
        return ResponseEntity.ok("Portfolio deleted successfully!");
    }
}
