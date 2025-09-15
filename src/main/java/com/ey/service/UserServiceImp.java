package com.ey.service;
 
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.ey.entity.User;
import com.ey.repository.UserRepo;
 
@Service
public class UserServiceImp implements UserService {
 
    private final UserRepo userRepo;
 
    public UserServiceImp(UserRepo userRepo) {
        this.userRepo = userRepo;
    }
 
    @Override
    public List<User> getAllUsers() {
        return userRepo.findAll();
    }
 
    @Override
    public User getUserById(Long id) {
        return userRepo.findById(id).orElseThrow();
    }
 
    @Override
    public User createUser(User user) {
    	user.setCreatedAt(LocalDateTime.now());
        return userRepo.save(user);
    }
 
    @Override
    public User updateUser(Long id, User user) {
        User existing = getUserById(id);
        existing.setFirstName(user.getFirstName());
        existing.setLastName(user.getLastName());
        existing.setEmail(user.getEmail());
        existing.setPassword(user.getPassword());
        existing.setRole(user.getRole());
        existing.setCreatedAt(LocalDateTime.now());
        return userRepo.save(existing);
    }
 
    @Override
    public void deleteUser(Long id) {
        userRepo.deleteById(id);
    }
}
 