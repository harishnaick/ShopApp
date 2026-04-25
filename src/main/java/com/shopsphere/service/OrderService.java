package com.shopsphere.service;

import com.shopsphere.exception.BadRequestException;
import com.shopsphere.exception.NotFoundException;
import com.shopsphere.exception.UnauthorizedException;
import com.shopsphere.model.CartItem;
import com.shopsphere.model.Order;
import com.shopsphere.model.OrderStatus;
import com.shopsphere.model.User;
import com.shopsphere.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class OrderService {
  private final OrderRepository orderRepository;
  private final CartService cartService;

  public OrderService(OrderRepository orderRepository, CartService cartService) {
    this.orderRepository = orderRepository;
    this.cartService = cartService;
  }

  @Transactional
  public Order placeOrder(User user) {
    List<CartItem> cart = cartService.getCart(user);
    if (cart.isEmpty()) {
      throw new BadRequestException("Cart is empty");
    }

    BigDecimal total = BigDecimal.ZERO;
    for (CartItem item : cart) {
      BigDecimal lineTotal = item.getProduct().getPrice().multiply(BigDecimal.valueOf(item.getQuantity()));
      total = total.add(lineTotal);
    }

    Order order = new Order();
    order.setUser(user);
    order.setTotalPrice(total);
    order.setStatus(OrderStatus.CREATED);

    Order saved = orderRepository.save(order);

    // Simplification: we do not persist order items to keep this beginner project small.
    // In real systems you'd store order_items for auditing and fulfillment.
    cartService.clearCart(user);

    return saved;
  }

  public List<Order> getOrdersForUser(User user) {
    return orderRepository.findByUserIdOrderByCreatedAtDesc(user.getId());
  }

  public List<Order> getAllOrders() {
    return orderRepository.findAll();
  }

  public Order getById(Long orderId) {
    return orderRepository.findById(orderId).orElseThrow(() -> new NotFoundException("Order not found"));
  }

  @Transactional
  public Order markPaid(Long orderId) {
    Order order = getById(orderId);
    order.setStatus(OrderStatus.PAID);
    return orderRepository.save(order);
  }

  /**
   * Beginner-friendly delete:
   * - Only the owner can delete
   * - Only allowed while the order is still CREATED
   */
  @Transactional
  public void deleteMyOrder(User user, Long orderId) {
    Order order = getById(orderId);
    if (!order.getUser().getId().equals(user.getId())) {
      throw new UnauthorizedException("You can only delete your own orders");
    }
    if (order.getStatus() != OrderStatus.CREATED) {
      throw new BadRequestException("Only CREATED orders can be deleted");
    }
    orderRepository.delete(order);
  }

  /**
   * Admin delete (hard delete). Useful for demo/admin cleanup.
   */
  @Transactional
  public void deleteAnyOrder(Long orderId) {
    Order order = getById(orderId);
    orderRepository.delete(order);
  }
}

