package com.shopsphere.controller;

import com.shopsphere.dto.ApiResponse;
import com.shopsphere.dto.auth.LoginRequest;
import com.shopsphere.dto.auth.RegisterRequest;
import com.shopsphere.model.User;
import com.shopsphere.service.AuthService;
import com.shopsphere.service.SessionService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class AuthController {
  private final AuthService authService;
  private final SessionService sessionService;

  public AuthController(AuthService authService, SessionService sessionService) {
    this.authService = authService;
    this.sessionService = sessionService;
  }

  /**
   * Requirement: POST /register
   */
  @PostMapping("/register")
  public ResponseEntity<User> register(@Valid @RequestBody RegisterRequest req) {
    return ResponseEntity.ok(authService.register(req));
  }

  /**
   * Requirement: POST /login
   * Stores the logged-in user's id in the server session.
   */
  @PostMapping("/login")
  public ResponseEntity<User> login(@Valid @RequestBody LoginRequest req, HttpSession session) {
    return ResponseEntity.ok(authService.login(req, session));
  }

  /**
   * Requirement: logout functionality
   */
  @PostMapping("/logout")
  public ResponseEntity<ApiResponse> logout(HttpSession session) {
    authService.logout(session);
    return ResponseEntity.ok(ApiResponse.ok("Logged out"));
  }

  /**
   * Returns the currently logged-in user (based on session cookie).
   * Used by the React UI to decide whether to show "Welcome <name>".
   */
  @GetMapping("/me")
  public ResponseEntity<User> me(HttpSession session) {
    return ResponseEntity.ok(sessionService.requireLoggedIn(session));
  }
}

