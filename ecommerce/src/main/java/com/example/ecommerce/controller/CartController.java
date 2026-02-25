package com.example.ecommerce.controller;

import com.example.ecommerce.dto.CartDTO;
import com.example.ecommerce.entity.cart;
import com.example.ecommerce.service.CartService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    // Add Item to cart
    @PostMapping("/add")
    public String addTocart(@RequestParam Long userId, @RequestParam Long productId, @RequestParam int quantity) {
        cartService.addTocart(userId, productId, quantity);
        return "ITEM ADDED TO CART";
    }

    // Get cart for user
    @GetMapping("/{userId}")
    public CartDTO getCart(@PathVariable Long userId) {

        return cartService.findCartByUser(userId);
    }

    // Remove item
    @DeleteMapping("/remove")
    public String removeItem(@RequestParam Long UserId, @RequestParam Long productId) {

        cartService.removeFromCart(UserId, productId);
        return "Item Removed";

    }

    // Clear the cart
    @DeleteMapping("/clear/{userId}")
    public String clearCart(@PathVariable Long userId) {
        cartService.clearcart(userId);
        return "Cart Cleared";
    }
}
