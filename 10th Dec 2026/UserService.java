
package com.cts.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cts.entity.User;
import com.cts.exception.UserNotFoundException;
import com.cts.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // 1. Get all users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // 2. Get user by ID
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
    }

    // 3. Create user
    public User saveUser(User user) {
        user.setId(null);
        return userRepository.save(user);
    }

    // 4. Update user
    public User updateUser(Long id, User updatedUser) {

        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));

        existingUser.setUsername(updatedUser.getUsername());
        existingUser.setEmail(updatedUser.getEmail());

        return userRepository.save(existingUser);
    }

    // 5. Delete user
    public void deleteUserById(Long id) {

        if (!userRepository.existsById(id)) {
            throw new UserNotFoundException(id);
        }

        userRepository.deleteById(id);
    }

    // 6. Derived Query
    public User getUserByUsername(String username) {

        return userRepository.findByUsername(username)
                .orElseThrow(() ->
                    new RuntimeException("User not found"));
    }

    // 7. Derived Query
    public List<User> searchByEmail(String keyword) {
        return userRepository.findByEmailContaining(keyword);
    }

    // 8. Named Query
    public User getUserByEmail(String email) {

        return userRepository.findByEmail(email);
    }

    // 9. Native SQL Query
    public List<User> searchByUsername(String name) {
        return userRepository.searchByUsername(name);
    }
}
