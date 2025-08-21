package com.example.authservice.service;

import com.example.authservice.Entities.User;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.List;
import java.util.Optional;

public interface UserService extends UserDetailsService {
    List<User> getAllUsers();
    Optional<User> getUserById(Long id);
    Optional<User> getUserByEmail(String email);
    User saveUser(User user);
    User updateUser(Long id, User updatedUser);
    void deleteUserById(Long id);
    void deleteUserByEmail(String email);
    void updatePassword(String email, String newPassword);
}
