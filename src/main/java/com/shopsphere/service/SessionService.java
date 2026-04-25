package com.shopsphere.service;

import com.shopsphere.exception.UnauthorizedException;
import com.shopsphere.model.User;
import com.shopsphere.model.UserRole;
import com.shopsphere.util.SessionConstants;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Service;

@Service
public class SessionService {
  private final UserService userService;

  public SessionService(UserService userService) {
    this.userService = userService;
  }

  public User requireLoggedIn(HttpSession session) {
    Object userIdObj = session.getAttribute(SessionConstants.USER_ID);
    if (userIdObj == null) {
      throw new UnauthorizedException("You must be logged in");
    }
    Long userId = (Long) userIdObj;
    return userService.getById(userId);
  }

  public User requireAdmin(HttpSession session) {
    User user = requireLoggedIn(session);
    if (user.getRole() != UserRole.ADMIN) {
      throw new UnauthorizedException("Admin access required");
    }
    return user;
  }
}

