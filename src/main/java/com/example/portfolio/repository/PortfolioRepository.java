package com.example.portfolio.repository;

import com.example.portfolio.entity.Portfolio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PortfolioRepository extends JpaRepository<Portfolio, Long> {

        // Optional: if you want to get the last portfolio by ID
        Portfolio findTopByOrderByIdDesc();

}
