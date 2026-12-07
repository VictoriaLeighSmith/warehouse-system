package com.warehousesystem.rest.order;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/orders")
@RestController
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Order createOrder(@Valid @RequestBody Order order) {
        return orderService.createOrder(order);
    }

    @GetMapping("/priority/inorder")
    public List<Order> getAllOrdersByPriority() {
        return orderService.getOrdersInPriorityOrder();
    }

    @GetMapping("/priority/highest")
    public Order getOrderByHighestPriority() {
        return orderService.getHighestPriorityOrder();
    }

    @GetMapping("/priority/lowest")
    public Order getOrderByLowestPriority() {
        return orderService.getLowestPriorityOrder();
    }
}
