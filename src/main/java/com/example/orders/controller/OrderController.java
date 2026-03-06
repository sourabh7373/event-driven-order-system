
package com.example.orders.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;
import com.example.orders.model.Order;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private Map<String, Order> db = new HashMap<>();

    @PostMapping
    public Order create(@RequestBody Order order){
        order.setId(UUID.randomUUID().toString());
        db.put(order.getId(), order);
        return order;
    }

    @GetMapping
    public Collection<Order> all(){
        return db.values();
    }
}
