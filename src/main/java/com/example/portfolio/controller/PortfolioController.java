package com.example.portfolio.controller;

import com.example.portfolio.entity.Portfolio;
import com.example.portfolio.service.PortfolioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/portfolio")
public class PortfolioController {

    @Autowired
    private PortfolioService service;

    @PostMapping("/add/{employeeId}")
    public ResponseEntity<?> add(@PathVariable Long employeeId,
                                 @RequestBody @Valid Portfolio portfolio) {
        try {
            return ResponseEntity.ok(service.addPortfolio(employeeId, portfolio));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/get-portfolio/{employeeId}")
    public ResponseEntity<?> get(@PathVariable Long employeeId) {
        try {
            return ResponseEntity.ok(service.getPortfolio(employeeId));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/delete/{employeeId}")
    public ResponseEntity<?> delete(@PathVariable Long employeeId) {
        try {
            return ResponseEntity.ok(service.deletePortfolio(employeeId));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PatchMapping("/update/{portfolioId}")
    public ResponseEntity<?> update(@PathVariable Long portfolioId,
                                    @RequestBody Portfolio portfolio) {
        try {
            return ResponseEntity.ok(service.updatePortfolio(portfolioId, portfolio));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
