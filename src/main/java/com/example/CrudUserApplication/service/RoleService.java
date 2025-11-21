package com.example.CrudUserApplication.service;

import com.example.CrudUserApplication.entity.Role;
import com.example.CrudUserApplication.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleService {

    private final RoleRepository repository;

    public Role create(Role role) {
        return repository.save(role);
    }

    public List<Role> getAll() {
        return repository.findAll();
    }

    public Role getByName(String name) {
        return repository.findByName(name);
    }
}