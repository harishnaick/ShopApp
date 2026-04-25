package com.shopsphere.controller;

import com.shopsphere.dto.cart.AddToCartRequest;
import com.shopsphere.model.CartItem;
import com.shopsphere.model.User;
import com.shopsphere.service.CartService;
import com.shopsphere.service.SessionService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
public class CartController {
  private final CartService cartService;
  private final SessionService sessionService;

  public CartController(CartService cartService, SessionService sessionService) {
    this.cartService = cartService;
    this.sessionService = sessionService;
  }

  @PostMapping("/items")
  public ResponseEntity<CartItem> addToCart(@Valid @RequestBody AddToCartRequest req, HttpSession session) {
    User user = sessionService.requireLoggedIn(session);
    return ResponseEntity.ok(cartService.addToCart(user, req));
  }

  @GetMapping
  public ResponseEntity<List<CartItem>> viewCart(HttpSession session) {
    User user = sessionService.requireLoggedIn(session);
    return ResponseEntity.ok(cartService.getCart(user));
  }

  /**
   * Removes a cart item by product id (simpler for beginners).
   */
  @DeleteMapping("/items/{productId}")
  public ResponseEntity<Void> removeFromCart(@PathVariable Long productId, HttpSession session) {
    User user = sessionService.requireLoggedIn(session);
    cartService.removeFromCart(user, productId);
    return ResponseEntity.noContent().build();
  }
}

