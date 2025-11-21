package com.example.CrudUserApplication.service;

import com.example.CrudUserApplication.entity.Salary;
import com.example.CrudUserApplication.entity.User;
import com.example.CrudUserApplication.repository.SalaryRepository;
import com.example.CrudUserApplication.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SalaryService {

    private final SalaryRepository salaryRepository;
    private final UserRepository userRepository;

    public SalaryService(SalaryRepository salaryRepository, UserRepository userRepository) {
        this.salaryRepository = salaryRepository;
        this.userRepository = userRepository;
    }

    // Restituisce tutti i salari
    public List<Salary> getAll() {
        return salaryRepository.findAll();
    }

    // Restituisce lo salary di uno specifico utente
    public Salary getSalaryByUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Utente non trovato con ID: " + userId));
        return salaryRepository.findByUser(user);
    }

    // Crea un salary per un utente specifico
    public Salary createSalary(Long userId, Salary salary) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Utente non trovato con ID: " + userId));
        salary.setUser(user);
        return salaryRepository.save(salary);
    }

    // Aggiorna un salary esistente
    public Salary updateSalary(Long salaryId, Salary updatedSalary) {
        Salary salary = salaryRepository.findById(salaryId)
                .orElseThrow(() -> new RuntimeException("Salary non trovato con ID: " + salaryId));
        salary.setAmount(updatedSalary.getAmount());
        return salaryRepository.save(salary);
    }

    // Elimina un salary
    public void deleteSalary(Long salaryId) {
        salaryRepository.deleteById(salaryId);
    }
}