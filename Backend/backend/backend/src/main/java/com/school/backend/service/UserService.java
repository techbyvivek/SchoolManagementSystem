package com.school.backend.service;

import com.school.backend.entity.User;
import java.util.List;
import java.util.Optional;

public interface UserService {
    Optional<User> login(String username, String password);
    User register(User user);
    Optional<User> getByUsername(String username);
    List<User> getAllUsers();
    boolean changePassword(String username, String oldPassword, String newPassword);
}
