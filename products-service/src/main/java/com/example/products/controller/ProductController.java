package com.example.products.controller;

import com.example.products.entity.Product;
import com.example.products.service.ProductService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService service;
    private final RestTemplate restTemplate;
    public ProductController(ProductService service, RestTemplate restTemplate){
        this.service = service;
        this.restTemplate = restTemplate;
    }

    @GetMapping
    public List<Product> all(){ return service.all(); }

    @PostMapping
    public Product add(@RequestBody Product p){ return service.save(p); }

    // Example: call Orders service to get orders info
    @GetMapping("/orders-from-orders-service")
    public String ordersFromOrdersService(){
        // Uses Eureka discovery; the orders service registers as "orders-service"
        String url = "http://orders-service:8082/orders";
        try {
            return restTemplate.getForObject(url, String.class);
        } catch (Exception e){
            return "failed to call orders service: "+e.getMessage();
        }
    }
}
