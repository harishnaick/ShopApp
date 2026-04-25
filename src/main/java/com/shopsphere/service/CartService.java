package com.shopsphere.service;

import com.shopsphere.dto.cart.AddToCartRequest;
import com.shopsphere.exception.BadRequestException;
import com.shopsphere.exception.NotFoundException;
import com.shopsphere.model.CartItem;
import com.shopsphere.model.Product;
import com.shopsphere.model.User;
import com.shopsphere.repository.CartItemRepository;
import com.shopsphere.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CartService {
  private final CartItemRepository cartItemRepository;
  private final ProductRepository productRepository;

  public CartService(CartItemRepository cartItemRepository, ProductRepository productRepository) {
    this.cartItemRepository = cartItemRepository;
    this.productRepository = productRepository;
  }

  @Transactional
  public CartItem addToCart(User user, AddToCartRequest req) {
    if (req.getQuantity() == null || req.getQuantity() <= 0) {
      throw new BadRequestException("Quantity must be at least 1");
    }

    Product product = productRepository.findById(req.getProductId())
        .orElseThrow(() -> new NotFoundException("Product not found"));

    CartItem item = cartItemRepository.findByUserIdAndProductId(user.getId(), product.getId())
        .orElseGet(() -> new CartItem(user, product, 0));

    item.setQuantity(item.getQuantity() + req.getQuantity());
    return cartItemRepository.save(item);
  }

  public List<CartItem> getCart(User user) {
    return cartItemRepository.findByUserId(user.getId());
  }

  @Transactional
  public void removeFromCart(User user, Long productId) {
    CartItem item = cartItemRepository.findByUserIdAndProductId(user.getId(), productId)
        .orElseThrow(() -> new NotFoundException("Cart item not found for that product"));
    cartItemRepository.delete(item);
  }

  @Transactional
  public void clearCart(User user) {
    cartItemRepository.deleteByUserId(user.getId());
  }
}

