package com.example.CrudUserApplication.repository;

import com.example.CrudUserApplication.entity.Salary;
import com.example.CrudUserApplication.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SalaryRepository extends JpaRepository<Salary, Long> {
    Salary findByUser(User user);
}