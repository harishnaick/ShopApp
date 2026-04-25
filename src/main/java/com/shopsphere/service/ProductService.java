package com.shopsphere.service;

import com.shopsphere.dto.product.ProductRequest;
import com.shopsphere.exception.NotFoundException;
import com.shopsphere.model.Product;
import com.shopsphere.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
  private final ProductRepository productRepository;

  public ProductService(ProductRepository productRepository) {
    this.productRepository = productRepository;
  }

  public Product add(ProductRequest req) {
    Product p = new Product();
    p.setName(req.getName());
    p.setPrice(req.getPrice());
    p.setDescription(req.getDescription());
    return productRepository.save(p);
  }

  public List<Product> getAll() {
    return productRepository.findAll();
  }

  public Product getById(Long id) {
    return productRepository.findById(id).orElseThrow(() -> new NotFoundException("Product not found"));
  }

  public Product update(Long id, ProductRequest req) {
    Product p = getById(id);
    p.setName(req.getName());
    p.setPrice(req.getPrice());
    p.setDescription(req.getDescription());
    return productRepository.save(p);
  }

  public void delete(Long id) {
    Product p = getById(id);
    productRepository.delete(p);
  }
}

