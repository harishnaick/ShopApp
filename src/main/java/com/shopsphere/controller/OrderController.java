package com.shopsphere.controller;

import com.shopsphere.model.Order;
import com.shopsphere.model.User;
import com.shopsphere.service.OrderService;
import com.shopsphere.service.SessionService;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {
  private final OrderService orderService;
  private final SessionService sessionService;

  public OrderController(OrderService orderService, SessionService sessionService) {
    this.orderService = orderService;
    this.sessionService = sessionService;
  }

  /**
   * Place order using the current user's cart.
   */
  @PostMapping
  public ResponseEntity<Order> placeOrder(HttpSession session) {
    User user = sessionService.requireLoggedIn(session);
    return ResponseEntity.ok(orderService.placeOrder(user));
  }

  /**
   * View user orders.
   */
  @GetMapping
  public ResponseEntity<List<Order>> myOrders(HttpSession session) {
    User user = sessionService.requireLoggedIn(session);
    return ResponseEntity.ok(orderService.getOrdersForUser(user));
  }

  /**
   * Delete (cancel) my order.
   * For simplicity we allow hard delete only when status is CREATED.
   */
  @DeleteMapping("/{orderId}")
  public ResponseEntity<Void> deleteMyOrder(@PathVariable Long orderId, HttpSession session) {
    User user = sessionService.requireLoggedIn(session);
    orderService.deleteMyOrder(user, orderId);
    return ResponseEntity.noContent().build();
  }
}

