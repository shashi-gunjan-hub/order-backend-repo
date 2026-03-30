package org.order.orderservice.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="order_id")
    private Long id;
    @Column(name="product_id")
    private Long productId;
    @Column(name="quantity")
    private Integer quantity;
    @Column(name="price")
    private Double price;
    @Column(name="total_amount")
    private Double totalAmount;
    @Column(name="status")
    private Boolean status;
    @Column(name="created_at")
    private LocalDateTime createdAt;
    @Column(name="updated_at")
    private LocalDateTime updateAt;
}

