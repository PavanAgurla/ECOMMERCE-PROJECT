package com.example.product;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProductController {

  @GetMapping("/products")
  public List<String> getProducts() {
    return List.of(
      "Laptop - ₹65000",
      "Mobile - ₹30000",
      "Headphones - ₹2000"
    );
  }
}
