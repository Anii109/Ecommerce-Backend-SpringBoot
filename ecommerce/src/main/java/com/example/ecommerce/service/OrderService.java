package com.example.ecommerce.service;

import com.example.ecommerce.dto.OrderDTO;
import com.example.ecommerce.dto.OrderItemDTO;
import com.example.ecommerce.entity.*;
import com.example.ecommerce.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepo orderRepo;
    private final OrderItemRepo orderItemRepo;
    private final CartRepo cartRepo;
    private final CartItemRepo cartItemRepo;
    private final ProductRepo productRepo;
    private final UserRepo userRepo;

    public OrderService(
            OrderRepo orderRepo,
            OrderItemRepo orderItemRepo,
            CartRepo cartRepo,
            CartItemRepo cartItemRepo,
            ProductRepo productRepo,
            UserRepo userRepo) {
        this.orderRepo = orderRepo;
        this.orderItemRepo = orderItemRepo;
        this.cartRepo = cartRepo;
        this.cartItemRepo = cartItemRepo;
        this.productRepo = productRepo;
        this.userRepo = userRepo;
    }

    // Place Order
    @Transactional
    public orders placeOrder(Long userId) {
        users user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("USER NOT FOUND"));
        cart cart = cartRepo.findByUser(user).orElseThrow(() -> new RuntimeException("CART NOT FOUND"));

        List<cartItem> cartItems = cart.getCartItems();
        if (cartItems.isEmpty()) {
            throw new RuntimeException("CART IS EMPTY NEED HAVE CART TO ORDER");
        }
        orders order = new orders();
        order.setUser(user);
        order.setOrderDate(LocalDateTime.now());
        order.setStatus("PLACED");
        order = orderRepo.save(order);
        List<orderItem> orderItems = new java.util.ArrayList<>();
        List<product> productsToUpdate = new java.util.ArrayList<>();

        for (cartItem ci : cartItems) {
            orderItem oi = new orderItem();
            oi.setOrder(order);
            oi.setProduct(ci.getProduct());
            oi.setQuantity(ci.getQuantity());
            oi.setPriceAtPurchase(ci.getProduct().getPrice());
            orderItems.add(oi);

            product product = ci.getProduct();
            int newStock = product.getStock() - ci.getQuantity();
            if (newStock < 0) {
                throw new RuntimeException("Insufficient stock for product: " + product.getName());
            }
            product.setStock(newStock);
            productsToUpdate.add(product);
        }

        orderItemRepo.saveAll(orderItems);
        productRepo.saveAll(productsToUpdate);
        cartItemRepo.deleteAllByCart(cart);
        return order;

    }

    public List<OrderDTO> getOrdersByUser(Long userId) {

        users user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("USER NOT FOUND"));

        List<orders> orders=orderRepo.findByUserId(userId);
        List<OrderDTO> orderDTOS=new ArrayList<>();
        for(orders o:orders){

            //convert the order item for the current order
            List<OrderItemDTO> itemDTOs=new ArrayList<>();
            double totalAmount= 0.0F;
            for(orderItem oi: o.getOrderItems()){
                totalAmount += oi.getPriceAtPurchase() * oi.getQuantity();
                OrderItemDTO itemDTO=new OrderItemDTO(
                        oi.getId(),
                        oi.getProduct(),
                        oi.getQuantity(),
                        oi.getPriceAtPurchase()
                );
                itemDTOs.add(itemDTO);
            }
            //convert order to orderDTO
            OrderDTO orderDTO=new OrderDTO(
                          o.getId(),
                          o.getUser().getId(),
                          totalAmount,
                          o.getOrderDate(),
                          o.getStatus(),
                          itemDTOs

            );orderDTOS.add(orderDTO);

        }
        return orderDTOS;


    }

    public OrderDTO getOrderById(Long orderId) {

        orders order= orderRepo.findById(orderId)
                .orElseThrow(() -> new RuntimeException("ORDER NOT FOUND"));
        users user=order.getUser();
        List<OrderItemDTO> itemDTOS=new ArrayList<>();
        double totalAmount=0.0;
        for(orderItem oi:order.getOrderItems()){
            totalAmount+=oi.getPriceAtPurchase()*oi.getQuantity();
            OrderItemDTO itemDTO=new OrderItemDTO(
                    oi.getId(),
                    oi.getProduct(),
                    oi.getQuantity(),
                    oi.getPriceAtPurchase()
            );
            itemDTOS.add(itemDTO);

        }
        return  new OrderDTO(
                order.getId(),
                user.getId(),
                totalAmount,
                order.getOrderDate(),
                order.getStatus(),
                itemDTOS
        );

    }

}
