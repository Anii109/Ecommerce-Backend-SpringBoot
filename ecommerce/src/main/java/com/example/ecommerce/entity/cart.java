package com.example.ecommerce.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.example.ecommerce.entity.users;
import jakarta.persistence.Id;


import java.util.List;

@Entity
@Table(name = "cart")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class cart {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id")
    private users user;

    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL)
    private List<cartItem> cartItems;


}

//@Service
//@RequiredArgsConstructor
//public class CartService {
//
//    private final CartRepo cartRepo;
//    private final CartItemRepo cartItemRepo;
//    private final ProductRepo productRepo;
//    private final UserRepo userRepo;
//
//    //  Add product to cart
//    public void addToCart(Long userId, Long productId, int quantity) {
//
//        user user = userRepo.findById(userId)
//                .orElseThrow(() -> new RuntimeException("User not found"));
//
//        cart cart = cartRepo.findByUser(user)
//                .orElseGet(() -> {
//                    cart newCart = new cart();
//                    newCart.setUser(user);
//                    return cartRepo.save(newCart);
//                });
//
//        product product = productRepo.findById(productId)
//                .orElseThrow(() -> new RuntimeException("Product not found"));
//
//        CartItem cartItem = cartItemRepo
//                .findByCartAndProduct(cart, product)
//                .orElseGet(() -> {
//                    CartItem ci = new CartItem();
//                    ci.setCart(cart);
//                    ci.setProduct(product);
//                    ci.setQuantity(0);
//                    return ci;
//                });
//
//        cartItem.setQuantity(cartItem.getQuantity() + quantity);
//        cartItemRepo.save(cartItem);
//    }
//
//    // 2️⃣ Remove product from cart
//    public void removeFromCart(Long userId, Long productId) {
//
//        cart cart = cartRepo.findByUserId(userId)
//                .orElseThrow(() -> new RuntimeException("Cart not found"));
//
//        cartItemRepo.deleteByCartIdAndProductId(cart.getId(), productId);
//    }
//
//    // 3️⃣ View cart items
//    public List<CartItem> getCartItems(Long userId) {
//
//        cart cart = cartRepo.findByUserId(userId)
//                .orElseThrow(() -> new RuntimeException("Cart not found"));
//
//        return cartItemRepo.findByCart(cart);
//    }
//
//    // 4️⃣ Clear cart
//    public void clearCart(Long userId) {
//
//        cart cart = cartRepo.findByUserId(userId)
//                .orElseThrow(() -> new RuntimeException("Cart not found"));
//
//        cartItemRepo.deleteAllByCart(cart);
//    }
//}
