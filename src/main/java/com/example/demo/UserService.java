package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;


    @Cacheable(value = "users", key = "#id")
    public User getUser(Long id) {
        System.out.println("Fetching from DB...");
        return repo.findById(id).orElse(null);
    }


    public User createUser(User user) {
        return repo.save(user);
    }

    @CachePut(value = "users", key = "#id")
    public User updateUser(Long id, User user) {
        User existing = repo.findById(id).orElseThrow();
        existing.setName(user.getName());
        existing.setEmail(user.getEmail());
        return repo.save(existing);
    }

    @CacheEvict(value = "users", key = "#id")
    public void deleteUser(Long id) {
        repo.deleteById(id);
    }
}