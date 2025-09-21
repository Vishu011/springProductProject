package com.example.orders.controller;

import com.example.orders.entity.OrderEntity;
import com.example.orders.service.OrderService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService service;
    private final RestTemplate restTemplate;
    public OrderController(OrderService service, RestTemplate restTemplate){
        this.service = service;
        this.restTemplate = restTemplate;
    }

    @GetMapping
    public List<OrderEntity> all(){ return service.all(); }

    @PostMapping
    public OrderEntity add(@RequestBody OrderEntity o){ return service.save(o); }

    // Example: call Products service to get products info
    @GetMapping("/products-from-products-service")
    public String productsFromProductsService(){
        String url = "http://products-service:8081/products";
        try {
            return restTemplate.getForObject(url, String.class);
        } catch (Exception e){
            return "failed to call products service: "+e.getMessage();
        }
    }
}
