package com.vithu.foodiehub_onlinefoodordering.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;

    // ✅ mappedBy MUST match Order.user
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Order> orders = new ArrayList<>();

    // ---------- Getters & Setters ----------
    public Long getId() {
        return id;
    }

    public List<Order> getOrders() {
        return orders;
    }
}
