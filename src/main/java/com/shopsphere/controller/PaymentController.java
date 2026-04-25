package com.shopsphere.controller;

import com.shopsphere.model.Order;
import com.shopsphere.service.PaymentService;
import com.shopsphere.service.SessionService;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
public class PaymentController {
  private final PaymentService paymentService;
  private final SessionService sessionService;

  public PaymentController(PaymentService paymentService, SessionService sessionService) {
    this.paymentService = paymentService;
    this.sessionService = sessionService;
  }

  /**
   * Simulate payment (no real gateway). Example:
   * POST /payments/simulate?orderId=1
   */
  @PostMapping("/simulate")
  public ResponseEntity<Order> simulate(@RequestParam Long orderId, HttpSession session) {
    sessionService.requireLoggedIn(session);
    return ResponseEntity.ok(paymentService.simulatePayment(orderId));
  }
}

