package com.shopsphere.controller;

import com.shopsphere.model.Order;
import com.shopsphere.model.User;
import com.shopsphere.service.OrderService;
import com.shopsphere.service.SessionService;
import com.shopsphere.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {
  private final SessionService sessionService;
  private final UserService userService;
  private final OrderService orderService;

  public AdminController(SessionService sessionService, UserService userService, OrderService orderService) {
    this.sessionService = sessionService;
    this.userService = userService;
    this.orderService = orderService;
  }

  /**
   * View all users (admin).
   */
  @GetMapping("/users")
  public ResponseEntity<List<User>> allUsers(HttpSession session) {
    sessionService.requireAdmin(session);
    return ResponseEntity.ok(userService.getAll());
  }

  /**
   * View all orders (admin).
   */
  @GetMapping("/orders")
  public ResponseEntity<List<Order>> allOrders(HttpSession session) {
    sessionService.requireAdmin(session);
    return ResponseEntity.ok(orderService.getAllOrders());
  }

  /**
   * Admin: delete any order (hard delete).
   */
  @DeleteMapping("/orders/{orderId}")
  public ResponseEntity<Void> deleteOrder(@PathVariable Long orderId, HttpSession session) {
    sessionService.requireAdmin(session);
    orderService.deleteAnyOrder(orderId);
    return ResponseEntity.noContent().build();
  }
}

