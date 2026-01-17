package com.me.onlineshopping.controller;

import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.me.onlineshopping.entity.Order;
import com.me.onlineshopping.entity.OrderItem;
import com.me.onlineshopping.entity.Product;
import com.me.onlineshopping.entity.ProductCategory;
import com.me.onlineshopping.repository.ProductRepository;
import com.me.onlineshopping.service.OrderService;

@RestController
@RequestMapping("orders")
public class OrderController {
	@Autowired
    OrderService orderService;
	@Autowired
	ProductRepository productRepository;

    @PostMapping("/checkout")
    public ResponseEntity<Order> checkout(@RequestBody Order order) {
        try {
             Order savedOrder = orderService.saveOrder(order);
             
             for (OrderItem itemDTO : order.getItems()) {
                 OrderItem item = new OrderItem();
                 item.setProductName(itemDTO.getProductName());
                 item.setQuantity(itemDTO.getQuantity());
                 item.setPrice(itemDTO.getPrice());
                 item.setOrder(order);

                 Product product = productRepository.findById(itemDTO.getProductId())
                         .orElseThrow(() -> new Exception("Product not found: " + itemDTO.getProductId()));
                 if (product.getProductQuantity() < itemDTO.getQuantity()) {
                     throw new Exception("Insufficient quantity for product: " + product.getProductName());
                 }
                 product.setProductQuantity(product.getProductQuantity() - itemDTO.getQuantity());
                 productRepository.save(product);
             }
             
             return new ResponseEntity<>( savedOrder , HttpStatus.CREATED);
        } catch (Exception e) {
        	return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @GetMapping("/display")
    public ResponseEntity<List<Order>> getAllOrders() {
        List<Order> orders = orderService.getAllOrders();
        return ResponseEntity.ok(orders);
    }
    
    @GetMapping("/email")
    public ResponseEntity<List<Order>> getOrdersByCustomerEmail(@RequestParam String email) {
        List<Order> orders = orderService.getOrdersByCustomerEmail(email);
        return orders.isEmpty() ? ResponseEntity.status(HttpStatus.NOT_FOUND).build() : ResponseEntity.ok(orders);
    }
    
}