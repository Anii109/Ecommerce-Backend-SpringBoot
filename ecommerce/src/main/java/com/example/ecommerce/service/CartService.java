package com.example.ecommerce.service;

import com.example.ecommerce.dto.CartDTO;
import com.example.ecommerce.dto.CartItemDTO;
import com.example.ecommerce.dto.UserSummaryDTO;
import com.example.ecommerce.entity.cart;
import com.example.ecommerce.entity.cartItem;
import com.example.ecommerce.entity.product;
import com.example.ecommerce.entity.users;
import com.example.ecommerce.repository.CartItemRepo;
import com.example.ecommerce.repository.CartRepo;
import com.example.ecommerce.repository.ProductRepo;
import com.example.ecommerce.repository.UserRepo;
import org.apache.catalina.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {
    private final CartRepo cartRepo;
    private final ProductRepo productRepo;
    private final UserRepo userRepo;
    private final CartItemRepo cartItemRepo;

    public CartService(CartRepo cartRepo,
            ProductRepo productRepo,
            UserRepo userRepo,
            CartItemRepo cartItemRepo) {
        this.cartRepo = cartRepo;
        this.productRepo = productRepo;
        this.userRepo = userRepo;
        this.cartItemRepo = cartItemRepo;
    }

    public void addTocart(Long userId, Long productId, int quantity) {
        users user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException(("USER NOT FOUND")));
        cart cart = cartRepo.findByUser(user).orElseGet(
                () -> {
                    cart newCart = new cart();
                    newCart.setUser(user);
                    return cartRepo.save(newCart);
                });
        product product = productRepo.findById(productId).orElseThrow(() -> new RuntimeException("PRODUCT NOT FOUND"));
        cartItem cartItem = cartItemRepo.findByCartAndProduct(cart, product)
                .orElseGet(() -> {
                    cartItem ci = new cartItem();
                    ci.setCart(cart);
                    ci.setProduct(product);
                    ci.setQuantity(0);
                    return ci;

                });
        cartItem.setQuantity(cartItem.getQuantity() + quantity);
        cartItemRepo.save(cartItem);

    }

    // Remove product from cart
    public void removeFromCart(Long userId, Long productId) {
        cart cart = cartRepo.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("CART NOT FOUND"));
        cartItemRepo.deleteByCartIdAndProductId(cart.getId(), productId);
    }

    // View Items in cart
    public List<cartItem> getcartItems(Long userId) {

        cart cart = cartRepo.findByUserId(userId).orElseThrow(() -> new RuntimeException("CART NOT FOUND"));
        return cartItemRepo.findByCart(cart);
    }

    // clearcart
    public void clearcart(Long userId) {
        cart cart = cartRepo.findByUserId(userId).orElseThrow(() -> new RuntimeException("CART NOT FOUND"));
        cartItemRepo.deleteAllByCart(cart);
    }

    // find by car by user
    public CartDTO findCartByUser(Long userId) {
        cart c = cartRepo.findByUserId(userId).orElseThrow(() -> new RuntimeException("CART NOT FOUND"));


        UserSummaryDTO userDTO = new UserSummaryDTO(
                c.getUser().getId(),
                c.getUser().getName(),
                c.getUser().getEmail()
        );
       List<CartItemDTO> itemsDTOs=c.getCartItems()
               .stream()
               .map(ci -> new CartItemDTO(
                       ci.getId(),
                       ci.getProduct().getId(),
                       ci.getProduct().getName(),
                       ci.getProduct().getPrice(),
                       ci.getQuantity()
               )).toList();

       return new CartDTO(
               c.getId(),
               userDTO,
               itemsDTOs
       );
    }

}
