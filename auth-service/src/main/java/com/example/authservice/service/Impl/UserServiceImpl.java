package com.example.authservice.service.Impl;

import com.example.authservice.Entities.User;
import com.example.authservice.repository.UserRepository;
import com.example.authservice.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;


import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }


    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public User saveUser(User user) {
        if (user.getMotDePasse() != null && !user.getMotDePasse().isEmpty() && !user.getMotDePasse().startsWith("$2a$")) {
            user.setMotDePasse(passwordEncoder.encode(user.getMotDePasse()));
        }
        return userRepository.save(user);
    }

    @Override
    public User updateUser(Long id, User updatedUser) {
        return userRepository.findById(id).map(existingUser -> {
            existingUser.setNom(updatedUser.getNom());
            existingUser.setPrenom(updatedUser.getPrenom());
            existingUser.setEmail(updatedUser.getEmail());

            if (updatedUser.getMotDePasse() != null && !updatedUser.getMotDePasse().isEmpty()
                    && !updatedUser.getMotDePasse().startsWith("$2a$")) {
                existingUser.setMotDePasse(passwordEncoder.encode(updatedUser.getMotDePasse()));
            }

            existingUser.setNumeroTelephone(updatedUser.getNumeroTelephone());
            existingUser.setAdresse(updatedUser.getAdresse());
            existingUser.setRole(updatedUser.getRole());
            return userRepository.save(existingUser);
        }).orElseThrow(() -> new RuntimeException("Utilisateur non trouvé avec l'ID : " + id));
    }

    @Override
    public void deleteUserById(Long id) {
        userRepository.deleteById(id);
    }

    @Override
    public void deleteUserByEmail(String email) {
        userRepository.deleteByEmail(email);
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Utilisateur introuvable avec l'e-mail : " + email));
        return org.springframework.security.core.userdetails.User
                .withUsername(user.getEmail())
                .password(user.getMotDePasse())
                .roles(user.getRole().name())
                .build();
    }

    @Override
    public void updatePassword(String email, String newPassword) {
        userRepository.findByEmail(email).ifPresentOrElse(user -> {
            user.setMotDePasse(passwordEncoder.encode(newPassword));
            userRepository.save(user);
        }, () -> {
            throw new RuntimeException("Utilisateur non trouvé.");
        });
    }
}
