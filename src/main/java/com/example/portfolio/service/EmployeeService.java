package com.example.portfolio.service;

import com.example.portfolio.entity.Portfolio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PortfolioService {

    @Autowired
    private PortfolioRepository portfolioRepository;

    // Save a portfolio (with personal info + professional info + projects)
    public Portfolio savePortfolio(Portfolio portfolio) {
        return portfolioRepository.save(portfolio);
    }

    // Get all portfolios
    public List<Portfolio> getAllPortfolios() {
        return portfolioRepository.findAll();
    }

    // Get portfolio by ID
    public Portfolio getPortfolioById(Long id) {
        return portfolioRepository.findById(id).orElse(null);
    }

    // Delete portfolio by ID
    public void deletePortfolio(Long id) {
        portfolioRepository.deleteById(id);
    }
}
