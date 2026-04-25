package com.shopsphere.controller;

import com.shopsphere.dto.product.ProductRequest;
import com.shopsphere.model.Product;
import com.shopsphere.service.ProductService;
import com.shopsphere.service.SessionService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
  private final ProductService productService;
  private final SessionService sessionService;

  public ProductController(ProductService productService, SessionService sessionService) {
    this.productService = productService;
    this.sessionService = sessionService;
  }

  /**
   * Get all products (public).
   */
  @GetMapping
  public ResponseEntity<List<Product>> getAll() {
    return ResponseEntity.ok(productService.getAll());
  }

  /**
   * Add product (admin).
   */
  @PostMapping
  public ResponseEntity<Product> add(@Valid @RequestBody ProductRequest req, HttpSession session) {
    sessionService.requireAdmin(session);
    return ResponseEntity.ok(productService.add(req));
  }

  /**
   * Update product (admin).
   */
  @PutMapping("/{id}")
  public ResponseEntity<Product> update(@PathVariable Long id, @Valid @RequestBody ProductRequest req, HttpSession session) {
    sessionService.requireAdmin(session);
    return ResponseEntity.ok(productService.update(id, req));
  }

  /**
   * Delete product (admin).
   */
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id, HttpSession session) {
    sessionService.requireAdmin(session);
    productService.delete(id);
    return ResponseEntity.noContent().build();
  }
}

