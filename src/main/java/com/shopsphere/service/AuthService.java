package com.shopsphere.service;

import com.shopsphere.dto.auth.LoginRequest;
import com.shopsphere.dto.auth.RegisterRequest;
import com.shopsphere.exception.BadRequestException;
import com.shopsphere.exception.UnauthorizedException;
import com.shopsphere.model.User;
import com.shopsphere.model.UserRole;
import com.shopsphere.repository.UserRepository;
import com.shopsphere.util.SessionConstants;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class AuthService {
  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;

  public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
    this.userRepository = userRepository;
    this.passwordEncoder = passwordEncoder;
  }

  public User register(RegisterRequest req) {
    if (userRepository.existsByEmail(req.getEmail())) {
      throw new BadRequestException("Email already registered");
    }

    UserRole role = UserRole.USER;
    if (req.getRole() != null && !req.getRole().isBlank()) {
      try {
        role = UserRole.valueOf(req.getRole().trim().toUpperCase(Locale.ROOT));
      } catch (IllegalArgumentException ignored) {
        throw new BadRequestException("Invalid role. Use USER or ADMIN");
      }
    }

    User user = new User();
    user.setName(req.getName());
    user.setEmail(req.getEmail());
    user.setPassword(passwordEncoder.encode(req.getPassword()));
    user.setRole(role);

    return userRepository.save(user);
  }

  public User login(LoginRequest req, HttpSession session) {
    User user = userRepository.findByEmail(req.getEmail())
        .orElseThrow(() -> new UnauthorizedException("Invalid email or password"));

    if (!passwordEncoder.matches(req.getPassword(), user.getPassword())) {
      throw new UnauthorizedException("Invalid email or password");
    }

    session.setAttribute(SessionConstants.USER_ID, user.getId());
    return user;
  }

  public void logout(HttpSession session) {
    session.invalidate();
  }
}

