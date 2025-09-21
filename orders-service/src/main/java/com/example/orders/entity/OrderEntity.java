package com.example.orders.entity;

import jakarta.persistence.*;
@Entity
public class OrderEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long productId;
    private Integer quantity;
    public OrderEntity(){}
    public OrderEntity(Long productId, Integer quantity){this.productId=productId;this.quantity=quantity;}
    public Long getId(){return id;}
    public Long getProductId(){return productId;}
    public Integer getQuantity(){return quantity;}
    public void setId(Long id){this.id=id;}
    public void setProductId(Long productId){this.productId=productId;}
    public void setQuantity(Integer quantity){this.quantity=quantity;}
}
