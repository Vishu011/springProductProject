package com.example.products.service;

import com.example.products.entity.Product;
import com.example.products.repo.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repo;
    public ProductService(ProductRepository repo){this.repo=repo;}
    public List<Product> all(){return repo.findAll();}
    public Product save(Product p){return repo.save(p);}
}
