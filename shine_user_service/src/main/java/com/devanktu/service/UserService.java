package com.devanktu.service;

import com.devanktu.domain.User;
import com.devanktu.exception.UserException;

import java.util.List;
import java.util.Optional;

public interface UserService {

    User createUser(User user);
    User getUserById(Long id) throws UserException;
    List<User> getAllUsers();
    void deleteUser(Long id) throws UserException;
    User updateUser(Long id, User user) throws UserException;

    User getUserFromJwt(String jwt) throws Exception;

}
