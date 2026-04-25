package com.shopsphere.service;

import com.shopsphere.exception.NotFoundException;
import com.shopsphere.model.User;
import com.shopsphere.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
  private final UserRepository userRepository;

  public UserService(UserRepository userRepository) {
    this.userRepository = userRepository;
  }

  public User getById(Long id) {
    return userRepository.findById(id).orElseThrow(() -> new NotFoundException("User not found"));
  }

  public User getByEmail(String email) {
    return userRepository.findByEmail(email).orElseThrow(() -> new NotFoundException("User not found"));
  }

  public List<User> getAll() {
    return userRepository.findAll();
  }
}

