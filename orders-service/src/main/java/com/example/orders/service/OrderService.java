package com.example.orders.service;

import com.example.orders.entity.OrderEntity;
import com.example.orders.repo.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    private final OrderRepository repo;
    public OrderService(OrderRepository repo){this.repo=repo;}
    public List<OrderEntity> all(){return repo.findAll();}
    public OrderEntity save(OrderEntity o){return repo.save(o);}
}
