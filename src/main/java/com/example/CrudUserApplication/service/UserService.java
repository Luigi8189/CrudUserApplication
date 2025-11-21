package com.example.CrudUserApplication.service;

import com.example.CrudUserApplication.entity.User;
import com.example.CrudUserApplication.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public User create(User user) {
        return repository.save(user);
    }

    public List<User> getAll() {
        return repository.findAll();
    }

    public User updateActive(Long id, boolean active) {
        User user = repository.findById(id).orElseThrow();
        user.setActive(active);
        return repository.save(user);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}