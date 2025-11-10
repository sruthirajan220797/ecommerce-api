package com.example.ecommerce.entity;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Purchase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
    @ManyToOne
    private  User user;
    @ManyToOne
    private  Product product;
    private  int  quantity;
    private LocalDateTime date;
}
