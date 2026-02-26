package com.example.portfolio.repository;

import com.example.portfolio.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//import java.lang.ScopedValue;
import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    Optional<Employee> findByEmail(String email);

    Optional<Employee> findByPhone(String phone);

    Optional<Employee> findByEmployeeId(Long employeeId);

    Optional<Employee> findByAadharNo(String aadharNo);


    boolean existsByAadharNo(String aadharNo);

    boolean existsByPanNO(String panNO);
    List<Employee> findByDesignation(String designation);

    List<Employee> findByAddressCity(String city);

    List<Employee> findByPortfolioSkillsContaining(String skill);

//    Optional<Employee> findByToken(String token);

}
