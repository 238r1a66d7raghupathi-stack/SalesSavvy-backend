package com.example.demo.entities;

import jakarta.persistence.*;

@Entity
@Table
public class CartItems {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int cartItemId;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public CartItems() {
    }

    public int getCartItemId() {
        return cartItemId;
    }

    public void setCartItemId(int cartItemId) {
        this.cartItemId = cartItemId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}