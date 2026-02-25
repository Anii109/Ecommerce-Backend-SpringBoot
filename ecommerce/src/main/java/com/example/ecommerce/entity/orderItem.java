package com.example.ecommerce.entity;


import jakarta.persistence.*;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table(name="order_item")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class orderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private orders order;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private product product;

    private int quantity;

    @Column(name = "price_at_purchase")
    private double priceAtPurchase;


}
