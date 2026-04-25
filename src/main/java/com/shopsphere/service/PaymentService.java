package com.shopsphere.service;

import com.shopsphere.exception.BadRequestException;
import com.shopsphere.model.Order;
import com.shopsphere.model.OrderStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PaymentService {
  private final OrderService orderService;

  public PaymentService(OrderService orderService) {
    this.orderService = orderService;
  }

  /**
   * Simulates a payment gateway by simply marking an order as PAID.
   */
  @Transactional
  public Order simulatePayment(Long orderId) {
    Order order = orderService.getById(orderId);
    if (order.getStatus() == OrderStatus.PAID) {
      throw new BadRequestException("Order is already PAID");
    }
    return orderService.markPaid(orderId);
  }
}

