package com.example.CrudUserApplication.controller;

import com.example.CrudUserApplication.entity.Salary;
import com.example.CrudUserApplication.service.SalaryService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/salaries")
public class SalaryController {

    private final SalaryService salaryService;

    public SalaryController(SalaryService salaryService) {
        this.salaryService = salaryService;
    }

    // Solo Admin può vedere tutti i salari
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<Salary> getAllSalaries() {
        return salaryService.getAll();
    }

    // Solo Admin può vedere lo salary di uno specifico utente
    @GetMapping("/user/{userId}")
    @PreAuthorize("hasRole('ADMIN')")
    public Salary getSalaryByUser(@PathVariable Long userId) {
        return salaryService.getSalaryByUser(userId);
    }

    // Solo Admin può creare uno salary
    @PostMapping("/user/{userId}")
    @PreAuthorize("hasRole('ADMIN')")
    public Salary createSalary(@PathVariable Long userId, @RequestBody Salary salary) {
        return salaryService.createSalary(userId, salary);
    }

    // Solo Admin può aggiornare uno salary
    @PutMapping("/{salaryId}")
    @PreAuthorize("hasRole('ADMIN')")
    public Salary updateSalary(@PathVariable Long salaryId, @RequestBody Salary updatedSalary) {
        return salaryService.updateSalary(salaryId, updatedSalary);
    }

    // Solo Admin può eliminare uno salary
    @DeleteMapping("/{salaryId}")
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteSalary(@PathVariable Long salaryId) {
        salaryService.deleteSalary(salaryId);
    }
}