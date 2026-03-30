package org.order.orderservice.controller;

import org.order.orderservice.entity.Order;
import org.order.orderservice.service.OrderService;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public Order create(@RequestBody Order order) {

        return service.createOrder(order);
    }

    @GetMapping("getAllOrder")
    public List<Order> getAll() {
        return service.getAllOrders();
    }

    @GetMapping("/{id}")
    public Order getById(@PathVariable Long id) {
        return service.getOrderById(id);
    }

    @PutMapping("/{id}")
    public Order updateStatus(@PathVariable Long id,
                              @RequestParam boolean status) {
        return service.updateOrderStatus(id, status);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteOrder(id);
        return "Order deleted successfully";
    }
}

