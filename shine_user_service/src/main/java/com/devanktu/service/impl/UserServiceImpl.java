package com.devanktu.service.impl;

import com.devanktu.domain.KeycloakUserDto;
import com.devanktu.domain.User;
import com.devanktu.exception.UserException;
import com.devanktu.repository.UserRepository;
import com.devanktu.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final KeycloakService keycloakService;

    public UserServiceImpl(UserRepository userRepository, KeycloakService keycloakService) {
        this.userRepository = userRepository;
        this.keycloakService = keycloakService;
    }

    @Override
    public User createUser(User user) {
        return this.userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return this.userRepository.findAll();
    }

    @Override
    public User getUserById(Long id) throws UserException {
        Optional<User> optionalUser = this.userRepository.findById(id);
        if (optionalUser.isPresent()) {
            return optionalUser.get();
        }
        throw new UserException("User not found");
    }

    @Override
    public User updateUser(Long id, User user) throws UserException {
        Optional<User> optionalUser = this.userRepository.findById(id);
        if(optionalUser.isEmpty()){
            throw new UserException("User not found with id " + id);
        }
        User currentUser = optionalUser.get();
        currentUser.setFullName(user.getFullName());
        currentUser.setUsername(user.getUsername());
        currentUser.setEmail(user.getEmail());
        currentUser.setPhone(user.getPhone());
        currentUser.setRole(user.getRole());
        return this.userRepository.save(currentUser);
    }

    @Override
    public User getUserFromJwt(String jwt) throws Exception {
        KeycloakUserDto keycloakUserDto = this.keycloakService.fetchUserProfileByJwt(jwt);
        return this.userRepository.findByEmail(keycloakUserDto.getEmail());
    }

    @Override
    public void deleteUser(Long id) throws UserException {
        Optional<User> optionalUser = this.userRepository.findById(id);
        if (optionalUser.isEmpty()) {
            throw new UserException("User not found with id" + id);
        }
        this.userRepository.deleteById(optionalUser.get().getId());
    }

}
